
package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class SupplyOrderEventListener {

    private final InventoryReservationService reservationService;
    private final StockReservationRepository reservationRepository;
    private final StockEventPublisher stockEventPublisher;

    /**
     * Listen for supply order events from the supplier service.
     */
    @KafkaListener(
            topics = "tradepulse.supplier.supply-orders",
            groupId = "inventory-service"
    )
    public void handleSupplyOrderEvent(SupplyOrderEvent event) {

        if (event == null) {
            log.warn("Received a null supply order event");
            return;
        }

        log.info(
                "Received supply order event: type={}, orderId={}, orderNumber={}",
                event.getEventType(),
                event.getOrderId(),
                event.getOrderNumber()
        );

        try {

            String eventType = event.getEventType();

            if (eventType == null || eventType.isBlank()) {
                log.warn("Ignoring supply order event with missing event type");
                return;
            }

            switch (eventType.toUpperCase()) {

                case "SUPPLY_ORDER_CREATED":
                case "CREATED":
                    handleCreated(event);
                    break;

                case "CONFIRMED":
                    handleConfirmed(event);
                    break;

                case "REJECTED":
                case "CANCELLED":
                    handleCancelled(event);
                    break;

                case "SHIPPED":
                    handleShipped(event);
                    break;

                case "DELIVERED":
                    handleDelivered(event);
                    break;

                default:
                    log.warn(
                            "Unsupported supply order event type: {}",
                            eventType
                    );
            }

        } catch (Exception exception) {

            log.error(
                    "Failed to process supply order event. orderId={}, error={}",
                    event.getOrderId(),
                    exception.getMessage(),
                    exception
            );

            throw exception;
        }
    }

    /**
     * Reserve supplier stock when a supply order is created.
     */
    private void handleCreated(SupplyOrderEvent event) {

        validateEvent(event);

        try {

            StockReservation reservation =
                    reservationService.reserveSupplierStock(
                            event.getSupplierId(),
                            event.getProductId(),
                            event.getOrderId(),
                            event.getOrderNumber(),
                            event.getQuantity()
                    );

            stockEventPublisher.publishReserved(
                    reservation,
                    event.getShopId()
            );

            log.info(
                    "Supplier stock reserved successfully for order {}",
                    event.getOrderNumber()
            );

        } catch (Exception exception) {

            log.error(
                    "Supplier stock reservation failed for order {}",
                    event.getOrderNumber(),
                    exception
            );

            stockEventPublisher.publishReservationFailed(
                    event.getSupplierId(),
                    event.getProductId(),
                    event.getOrderId(),
                    event.getOrderNumber(),
                    event.getQuantity(),
                    exception.getMessage()
            );

            throw exception;
        }
    }

    /**
     * Confirm an existing stock reservation.
     */
    private void handleConfirmed(SupplyOrderEvent event) {

        StockReservation reservation =
                findReservation(event.getOrderId());

        reservationService.confirmReservation(reservation.getId());

        log.info(
                "Supplier stock reservation confirmed for order {}",
                event.getOrderNumber()
        );
    }

    /**
     * Release supplier stock when an order is rejected or cancelled.
     */
    private void handleCancelled(SupplyOrderEvent event) {

        List<StockReservation> reservations =
                reservationRepository.findAllByOrderId(event.getOrderId());

        if (reservations == null || reservations.isEmpty()) {
            log.warn(
                    "No stock reservation found for cancelled/rejected order {}",
                    event.getOrderId()
            );
            return;
        }

        // Get the reservation associated with this order.
        StockReservation reservation = reservations.get(0);

        StockReservation released =
                reservationService.releaseReservation(reservation.getId());

        stockEventPublisher.publishReleased(
                released,
                event.getShopId()
        );

        log.info(
                "Supplier stock released for order {}",
                event.getOrderNumber()
        );
    }

    /**
     * Consume reserved supplier stock when an order is shipped.
     */
    private void handleShipped(SupplyOrderEvent event) {

        StockReservation reservation =
                findReservation(event.getOrderId());

        StockReservation consumed =
                reservationService.consumeReservation(reservation.getId());

        stockEventPublisher.publishConsumed(
                consumed,
                event.getShopId()
        );

        log.info(
                "Supplier stock consumed for shipped order {}",
                event.getOrderNumber()
        );
    }

    /**
     * Handle delivery confirmation.
     */
    private void handleDelivered(SupplyOrderEvent event) {

        log.info(
                "Supply order delivered. orderId={}, orderNumber={}",
                event.getOrderId(),
                event.getOrderNumber()
        );
    }

    /**
     * Find an existing reservation using its order ID.
     */
    private StockReservation findReservation(UUID orderId) {

        if (orderId == null) {
            throw new IllegalArgumentException(
                    "Order ID is required to locate stock reservation"
            );
        }

        List<StockReservation> reservations =
                reservationRepository.findAllByOrderId(orderId);

        if (reservations == null || reservations.isEmpty()) {
            throw new IllegalStateException(
                    "No stock reservation found for order: " + orderId
            );
        }

        if (reservations.size() > 1) {
            throw new IllegalStateException(
                    "Multiple stock reservations found for order: " + orderId
            );
        }

        return reservations.get(0);
    }

    /**
     * Validate required fields before reserving stock.
     */
    private void validateEvent(SupplyOrderEvent event) {

        if (event.getSupplierId() == null) {
            throw new IllegalArgumentException("Supplier ID is required");
        }

        if (event.getProductId() == null) {
            throw new IllegalArgumentException("Product ID is required");
        }

        if (event.getOrderId() == null) {
            throw new IllegalArgumentException("Order ID is required");
        }

        if (event.getOrderNumber() == null
                || event.getOrderNumber().isBlank()) {
            throw new IllegalArgumentException("Order number is required");
        }

        if (event.getQuantity() == null || event.getQuantity() <= 0) {
            throw new IllegalArgumentException(
                    "Order quantity must be greater than zero"
            );
        }
    }
}
