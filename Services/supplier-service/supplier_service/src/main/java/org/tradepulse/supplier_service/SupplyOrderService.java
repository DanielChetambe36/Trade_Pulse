package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.ProductServiceClient;
import org.tradepulse.supplier_service.ShopServiceClient;
import org.tradepulse.supplier_service.CreateSupplyOrderRequest;
import org.tradepulse.supplier_service.SupplyOrderResponse;
import org.tradepulse.supplier_service.SupplyOffer;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierShop;
import org.tradepulse.supplier_service.SupplyOrder;
import org.tradepulse.supplier_service.ExternalServiceException;
import org.tradepulse.supplier_service.ShopNotFoundException;
import org.tradepulse.supplier_service.SupplyOfferNotFoundException;
import org.tradepulse.supplier_service.SupplyOrderNotFoundException;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplyOrderMapper;
import org.tradepulse.supplier_service.SupplyOfferRepository;
import org.tradepulse.supplier_service.SupplyOrderRepository;
import org.tradepulse.supplier_service.SupplierRepository;
import org.tradepulse.supplier_service.SupplierShopRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplyOrderService {

    private final SupplyOrderRepository supplyOrderRepository;

    private final SupplyOfferRepository supplyOfferRepository;

    private final SupplierRepository supplierRepository;

    private final SupplierShopRepository supplierShopRepository;

    private final ProductServiceClient productServiceClient;

    private final ShopServiceClient shopServiceClient;

    private final SupplyOrderMapper supplyOrderMapper;

    private final InventoryServiceClient inventoryServiceClient;

    private final ApplicationEventPublisher applicationEventPublisher;


    private InventoryServiceClient.StockReservationResponse
    reserveSupplierStock(
            SupplyOrder order
    ) {

        try {

            InventoryServiceClient.StockReservationRequest request =
                    new InventoryServiceClient.StockReservationRequest(
                            order.getProductId(),
                            order.getQuantity(),
                            order.getId(),
                            "SUPPLY_ORDER"
                    );

            return inventoryServiceClient
                    .reserveSupplierStock(
                            order.getSupplierId(),
                            request
                    );

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to reserve supplier stock for order "
                            + order.getId(),
                    exception
            );
        }
    }
    /*
     * ==========================================================
     * CREATE ORDER
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse createOrder(
            CreateSupplyOrderRequest request
    ) {

        Supplier supplier =
                getSupplier(
                        request.getSupplierId()
                );

        validateSupplier(
                supplier
        );

        validateShop(
                request.getShopId()
        );

        validateSupplierShopRelationship(
                request.getSupplierId(),
                request.getShopId()
        );

        SupplyOffer offer =
                getSupplyOffer(
                        request.getSupplyOfferId()
                );

        validateOffer(
                offer,
                request.getSupplierId(),
                request.getQuantity()
        );

        validateProduct(
                offer.getProductId()
        );

        BigDecimal subtotal =
                offer.getWholesalePrice()
                        .multiply(
                                BigDecimal.valueOf(
                                        request.getQuantity()
                                )
                        );

        BigDecimal shippingCost =
                offer.getShippingCost() != null
                        ? offer.getShippingCost()
                        : BigDecimal.ZERO;

        BigDecimal total =
                subtotal.add(
                        shippingCost
                );

        SupplyOrder order =
                SupplyOrder.builder()
                        .orderNumber(
                                generateOrderNumber()
                        )
                        .supplierId(
                                request.getSupplierId()
                        )
                        .shopId(
                                request.getShopId()
                        )
                        .supplyOfferId(
                                offer.getId()
                        )
                        .productId(
                                offer.getProductId()
                        )
                        .quantity(
                                request.getQuantity()
                        )
                        .fulfilledQuantity(0)
                        .unitPrice(
                                offer.getWholesalePrice()
                        )
                        .subtotal(
                                subtotal
                        )
                        .shippingCost(
                                shippingCost
                        )
                        .totalAmount(
                                total
                        )
                        .status(
                                SupplyOrder.SupplyOrderStatus.PENDING
                        )
                        .build();
        InventoryServiceClient.StockReservationResponse reservation =
                reserveSupplierStock(
                        order
                );

        order.setInventoryReservationId(
                reservation.reservationId()
        );

        order.setStockReservedAt(
                Instant.now()
        );

        SupplyOrder saved =
                supplyOrderRepository.save(
                        order
                );
        applicationEventPublisher.publishEvent(
                new SupplyOrderApplicationEvent(
                        saved,
                        SupplyOrderApplicationEvent
                                .SupplyOrderEventType
                                .CREATED
                )
        );

        return supplyOrderMapper.toResponse(
                saved
        );
    }


    /*
     * ==========================================================
     * GET ORDER
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public SupplyOrderResponse getOrder(
            UUID orderId
    ) {

        return supplyOrderMapper.toResponse(
                getOrderEntity(orderId)
        );
    }


    /*
     * ==========================================================
     * SUPPLIER ORDERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplyOrderResponse> getSupplierOrders(
            UUID supplierId,
            Pageable pageable
    ) {

        return supplyOrderRepository
                .findBySupplierId(
                        supplierId,
                        pageable
                )
                .map(
                        supplyOrderMapper::toResponse
                );
    }


    /*
     * ==========================================================
     * SHOP ORDERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplyOrderResponse> getShopOrders(
            UUID shopId,
            Pageable pageable
    ) {

        return supplyOrderRepository
                .findByShopId(
                        shopId,
                        pageable
                )
                .map(
                        supplyOrderMapper::toResponse
                );
    }


    /*
     * ==========================================================
     * CONFIRM
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse confirmOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        requireStatus(
                order,
                SupplyOrder.SupplyOrderStatus.PENDING
        );

        confirmReservedStock(
                order
        );

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.CONFIRMED
        );

        order.setStockConfirmedAt(
                Instant.now()
        );
        SupplyOrder saved =
                supplyOrderRepository.save(
                        order
                );
        applicationEventPublisher.publishEvent(
                new SupplyOrderApplicationEvent(
                        saved,
                        SupplyOrderApplicationEvent
                                .SupplyOrderEventType
                                .CONFIRMED
                )
        );

        return supplyOrderMapper.toResponse(
                saved
        );
    }


    /*
     * ==========================================================
     * REJECT
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse rejectOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        requireStatus(
                order,
                SupplyOrder.SupplyOrderStatus.PENDING
        );

        releaseReservedStock(
                order
        );

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.REJECTED
        );

        SupplyOrder saved =
                supplyOrderRepository.save(
                        order
                );

        applicationEventPublisher.publishEvent(
                new SupplyOrderApplicationEvent(
                        saved,
                        SupplyOrderApplicationEvent
                                .SupplyOrderEventType
                                .REJECTED
                )
        );

        return supplyOrderMapper.toResponse(
                saved
        );
    }


    /*
     * ==========================================================
     * PROCESS
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse processOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        requireStatus(
                order,
                SupplyOrder.SupplyOrderStatus.CONFIRMED
        );

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.PROCESSING
        );

        return saveResponse(
                order
        );
    }


    /*
     * ==========================================================
     * SHIP
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse shipOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        requireStatus(
                order,
                SupplyOrder.SupplyOrderStatus.PROCESSING
        );

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.SHIPPED
        );

        order.setShippedAt(
                Instant.now()
        );

        SupplyOrder saved =
                supplyOrderRepository.save(
                        order
                );

        applicationEventPublisher.publishEvent(
                new SupplyOrderApplicationEvent(
                        saved,
                        SupplyOrderApplicationEvent
                                .SupplyOrderEventType
                                .SHIPPED
                )
        );

        return supplyOrderMapper.toResponse(
                saved
        );
    }


    /*
     * ==========================================================
     * DELIVER
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse deliverOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        requireStatus(
                order,
                SupplyOrder.SupplyOrderStatus.SHIPPED
        );

        receiveShopStock(
                order
        );

        order.setFulfilledQuantity(
                order.getQuantity()
        );

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.DELIVERED
        );

        order.setDeliveredAt(
                Instant.now()
        );

        SupplyOrder saved =
                supplyOrderRepository.save(
                        order
                );

        applicationEventPublisher.publishEvent(
                new SupplyOrderApplicationEvent(
                        saved,
                        SupplyOrderApplicationEvent
                                .SupplyOrderEventType
                                .DELIVERED
                )
        );

        return supplyOrderMapper.toResponse(
                saved
        );
    }


    /*
     * ==========================================================
     * COMPLETE
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse completeOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        requireStatus(
                order,
                SupplyOrder.SupplyOrderStatus.DELIVERED
        );

        order.setFulfilledQuantity(
                order.getQuantity()
        );

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.COMPLETED
        );

        order.setCompletedAt(
                Instant.now()
        );

        SupplyOrder saved =
                supplyOrderRepository.save(
                        order
                );

        applicationEventPublisher.publishEvent(
                new SupplyOrderApplicationEvent(
                        saved,
                        SupplyOrderApplicationEvent
                                .SupplyOrderEventType
                                .CANCELLED
                )
        );

        return supplyOrderMapper.toResponse(
                saved
        );
    }


    /*
     * ==========================================================
     * CANCEL
     * ==========================================================
     */

    @Transactional
    public SupplyOrderResponse cancelOrder(
            UUID orderId
    ) {

        SupplyOrder order =
                getOrderEntity(
                        orderId
                );

        if (
                order.getStatus()
                        == SupplyOrder.SupplyOrderStatus.DELIVERED
                        ||
                        order.getStatus()
                                == SupplyOrder.SupplyOrderStatus.COMPLETED
        ) {

            throw new IllegalStateException(
                    "Completed delivery cannot be cancelled"
            );
        }if (
                order.getInventoryReservationId()
                        != null
                        &&
                        order.getStatus()
                                != SupplyOrder.SupplyOrderStatus.SHIPPED
        ) {

            releaseReservedStock(
                    order
            );
        }

        order.setStatus(
                SupplyOrder.SupplyOrderStatus.CANCELLED
        );

        order.setCancelledAt(
                Instant.now()
        );

        return saveResponse(
                order
        );
    }


    /*
     * ==========================================================
     * VALIDATION
     * ==========================================================
     */

    private Supplier getSupplier(
            UUID supplierId
    ) {

        return supplierRepository
                .findById(
                        supplierId
                )
                .orElseThrow(
                        () ->
                                new SupplierNotFoundException(
                                        supplierId
                                )
                );
    }

    private InventoryServiceClient.InventoryResponse
    receiveShopStock(
            SupplyOrder order
    ) {

        try {

            InventoryServiceClient.StockReceiptRequest request =
                    new InventoryServiceClient.StockReceiptRequest(
                            order.getProductId(),
                            order.getQuantity(),
                            order.getId(),
                            "SUPPLY_ORDER"
                    );

            return inventoryServiceClient
                    .receiveShopStock(
                            order.getShopId(),
                            request
                    );

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to receive stock into shop",
                    exception
            );
        }
    }


    private void validateSupplier(
            Supplier supplier
    ) {

        if (
                supplier.getStatus()
                        != Supplier.SupplierStatus.ACTIVE
        ) {

            throw new IllegalStateException(
                    "Supplier is not active"
            );
        }
    }


    private void validateShop(
            UUID shopId
    ) {

        try {

            ShopServiceClient.ShopResponse shop =
                    shopServiceClient.getShop(
                            shopId
                    );

            if (shop == null) {

                throw new ShopNotFoundException(
                        shopId
                );
            }

        } catch (ShopNotFoundException exception) {

            throw exception;

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to validate shop",
                    exception
            );
        }
    }


    private void validateProduct(
            UUID productId
    ) {

        try {

            ProductServiceClient.ProductResponse product =
                    productServiceClient.getProduct(
                            productId
                    );

            if (product == null) {

                throw new IllegalStateException(
                        "Product does not exist"
                );
            }

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to validate product",
                    exception
            );
        }
    }


    private void validateSupplierShopRelationship(
            UUID supplierId,
            UUID shopId
    ) {

        SupplierShop relationship =
                supplierShopRepository
                        .findBySupplierIdAndShopId(
                                supplierId,
                                shopId
                        )
                        .orElseThrow(
                                () ->
                                        new IllegalStateException(
                                                "Supplier is not connected to this shop"
                                        )
                        );

        if (
                relationship.getStatus()
                        != SupplierShop.SupplierShopStatus.ACTIVE
        ) {

            throw new IllegalStateException(
                    "Supplier-shop relationship is not active"
            );
        }
    }


    private SupplyOffer getSupplyOffer(
            UUID offerId
    ) {

        return supplyOfferRepository
                .findById(
                        offerId
                )
                .orElseThrow(
                        () ->
                                new SupplyOfferNotFoundException(
                                        offerId
                                )
                );
    }


    private void validateOffer(
            SupplyOffer offer,
            UUID supplierId,
            Integer quantity
    ) {

        if (
                !offer.getSupplierId()
                        .equals(supplierId)
        ) {

            throw new IllegalStateException(
                    "Supply offer does not belong to supplier"
            );
        }

        if (
                offer.getStatus()
                        != SupplyOffer.SupplyOfferStatus.ACTIVE
        ) {

            throw new IllegalStateException(
                    "Supply offer is not active"
            );
        }

        if (
                !Boolean.TRUE.equals(
                        offer.getAvailableForOrder()
                )
        ) {

            throw new IllegalStateException(
                    "Supply offer is not available for ordering"
            );
        }

        if (
                quantity
                        < offer.getMinimumOrderQuantity()
        ) {

            throw new IllegalArgumentException(
                    "Quantity is below minimum order quantity"
            );
        }

        if (
                offer.getMaximumOrderQuantity() != null
                        &&
                        quantity
                                > offer.getMaximumOrderQuantity()
        ) {

            throw new IllegalArgumentException(
                    "Quantity exceeds maximum order quantity"
            );
        }

        if (
                offer.getAvailableQuantity()
                        < quantity
        ) {

            throw new IllegalArgumentException(
                    "Insufficient supplier stock"
            );
        }
    }


    private SupplyOrder getOrderEntity(
            UUID orderId
    ) {

        return supplyOrderRepository
                .findById(
                        orderId
                )
                .orElseThrow(
                        () ->
                                new SupplyOrderNotFoundException(
                                        orderId
                                )
                );
    }


    private void requireStatus(
            SupplyOrder order,
            SupplyOrder.SupplyOrderStatus expected
    ) {

        if (
                order.getStatus()
                        != expected
        ) {

            throw new IllegalStateException(
                    "Order must be "
                            + expected
                            + " but is "
                            + order.getStatus()
            );
        }
    }


    private SupplyOrderResponse saveResponse(
            SupplyOrder order
    ) {

        return supplyOrderMapper.toResponse(
                supplyOrderRepository.save(
                        order
                )
        );
    }


    private String generateOrderNumber() {

        return "SUP-"
                + System.currentTimeMillis()
                + "-"
                + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }

    private void confirmReservedStock(
            SupplyOrder order
    ) {

        if (
                order.getInventoryReservationId()
                        == null
        ) {

            throw new IllegalStateException(
                    "Supply order has no inventory reservation"
            );
        }

        try {

            inventoryServiceClient
                    .confirmSupplierStock(
                            order.getSupplierId(),
                            order.getInventoryReservationId()
                    );

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to confirm supplier stock",
                    exception
            );
        }
    }

    private void releaseReservedStock(
            SupplyOrder order
    ) {

        if (
                order.getInventoryReservationId()
                        == null
        ) {

            return;
        }

        try {

            inventoryServiceClient
                    .releaseSupplierStock(
                            order.getSupplierId(),
                            order.getInventoryReservationId()
                    );

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to release reserved supplier stock",
                    exception
            );
        }

    }
}
