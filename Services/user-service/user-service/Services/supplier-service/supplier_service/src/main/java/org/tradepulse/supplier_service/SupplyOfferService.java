package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.ProductServiceClient;
import org.tradepulse.supplier_service.CreateSupplyOfferRequest;
import org.tradepulse.supplier_service.SupplyOfferResponse;
import org.tradepulse.supplier_service.UpdateSupplyOfferRequest;
import org.tradepulse.supplier_service.SupplyOffer;
import org.tradepulse.supplier_service.SupplyOfferNotFoundException;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplyOfferMapper;
import org.tradepulse.supplier_service.SupplyOfferRepository;
import org.tradepulse.supplier_service.SupplierRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplyOfferService {

    private final SupplyOfferRepository offerRepository;

    private final SupplierRepository supplierRepository;

    private final SupplyOfferMapper offerMapper;

    private final ProductServiceClient productServiceClient;


    private void validateProduct(UUID productId) {

        try {

            ProductServiceClient.ProductResponse product =
                    productServiceClient.getProduct(
                            productId
                    );

            if (product == null) {

                throw new ProductNotFoundException(
                        productId
                );
            }

        } catch (ProductNotFoundException exception) {

            throw exception;

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to validate product: "
                            + productId,
                    exception
            );
        }
    }

    private Supplier getSupplier(
            UUID supplierId
    ) {

        return supplierRepository
                .findById(supplierId)
                .orElseThrow(
                        () -> new SupplierNotFoundException(
                                supplierId
                        )
                );
    }

    private Supplier validateSupplierCanSupply(
            UUID supplierId
    ) {

        Supplier supplier =
                getSupplier(supplierId);

        if (
                supplier.getStatus()
                        != Supplier.SupplierStatus.ACTIVE
        ) {

            throw new IllegalStateException(
                    "Supplier is not active and cannot create supply offers"
            );
        }

        return supplier;
    }

    private void validateOfferRequest(
            CreateSupplyOfferRequest request
    ) {

        if (
                request.getWholesalePrice() == null
                        ||
                        request.getWholesalePrice()
                                .signum() < 0
        ) {

            throw new IllegalArgumentException(
                    "Wholesale price cannot be negative"
            );
        }

        if (
                request.getMinimumOrderQuantity() == null
                        ||
                        request.getMinimumOrderQuantity() < 1
        ) {

            throw new IllegalArgumentException(
                    "Minimum order quantity must be greater than zero"
            );
        }

        if (
                request.getAvailableQuantity() == null
                        ||
                        request.getAvailableQuantity() < 0
        ) {

            throw new IllegalArgumentException(
                    "Available quantity cannot be negative"
            );
        }

        if (
                request.getMaximumOrderQuantity() != null
                        &&
                        request.getMaximumOrderQuantity()
                                < request.getMinimumOrderQuantity()
        ) {

            throw new IllegalArgumentException(
                    "Maximum order quantity cannot be lower than minimum order quantity"
            );
        }
    }

    @Transactional
    public SupplyOfferResponse publishOffer(
            UUID supplierId,
            UUID offerId
    ) {

        validateSupplierCanSupply(
                supplierId
        );

        SupplyOffer offer =
                supplyOfferRepository
                        .findById(offerId)
                        .orElseThrow(
                                () -> new SupplyOfferNotFoundException(
                                        offerId
                                )
                        );

        if (
                !offer.getSupplierId()
                        .equals(supplierId)
        ) {

            throw new IllegalStateException(
                    "Supplier does not own this supply offer"
            );
        }

        validateProduct(
                offer.getProductId()
        );

        if (
                offer.getAvailableQuantity() == null
                        ||
                        offer.getAvailableQuantity() <= 0
        ) {

            throw new IllegalStateException(
                    "Cannot publish an offer with no available stock"
            );
        }

        offer.setStatus(
                SupplyOffer.SupplyOfferStatus.ACTIVE
        );

        offer.setAvailableForOrder(
                true
        );

        return supplyOfferMapper.toResponse(
                supplyOfferRepository.save(
                        offer
                )
        );
    }


    /*
     * ==========================================================
     * CREATE
     * ==========================================================
     */

    @Transactional
    public SupplyOfferResponse createOffer(
            UUID supplierId,
            CreateSupplyOfferRequest request
    ) {

        ensureSupplierExists(supplierId);

        ensureProductExists(
                request.getProductId()
        );

        ensureOfferDoesNotExist(
                supplierId,
                request.getProductId()
        );

        validateQuantities(
                request.getMinimumOrderQuantity(),
                request.getMaximumOrderQuantity()
        );

        SupplyOffer offer =
                offerMapper.toEntity(request);

        offer.setSupplierId(
                supplierId
        );

        offer.setStatus(
                SupplyOffer.SupplyOfferStatus.DRAFT
        );

        if (request.getAvailableForOrder() == null) {

            offer.setAvailableForOrder(true);
        }

        SupplyOffer saved =
                offerRepository.save(offer);

        return offerMapper.toResponse(saved);
    }


    /*
     * ==========================================================
     * GET ONE
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public SupplyOfferResponse getOffer(
            UUID offerId
    ) {

        return offerMapper.toResponse(
                getEntity(offerId)
        );
    }


    /*
     * ==========================================================
     * GET SUPPLIER OFFERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplyOfferResponse> getSupplierOffers(
            UUID supplierId,
            Pageable pageable
    ) {

        ensureSupplierExists(supplierId);

        return offerRepository
                .findBySupplierId(
                        supplierId,
                        pageable
                )
                .map(offerMapper::toResponse);
    }


    /*
     * ==========================================================
     * GET PRODUCT OFFERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplyOfferResponse> getProductOffers(
            UUID productId,
            Pageable pageable
    ) {

        ensureProductExists(productId);

        return offerRepository
                .findByProductId(
                        productId,
                        pageable
                )
                .map(offerMapper::toResponse);
    }


    /*
     * ==========================================================
     * UPDATE
     * ==========================================================
     */

    @Transactional
    public SupplyOfferResponse updateOffer(
            UUID supplierId,
            UUID offerId,
            UpdateSupplyOfferRequest request
    ) {

        SupplyOffer offer =
                getSupplierOffer(
                        supplierId,
                        offerId
                );

        if (request.getMinimumOrderQuantity() != null
                || request.getMaximumOrderQuantity() != null) {

            Integer minimum =
                    request.getMinimumOrderQuantity() != null
                            ? request.getMinimumOrderQuantity()
                            : offer.getMinimumOrderQuantity();

            Integer maximum =
                    request.getMaximumOrderQuantity() != null
                            ? request.getMaximumOrderQuantity()
                            : offer.getMaximumOrderQuantity();

            validateQuantities(
                    minimum,
                    maximum
            );
        }

        offerMapper.updateEntity(
                request,
                offer
        );

        SupplyOffer updated =
                offerRepository.save(offer);

        return offerMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * PUBLISH
     * ==========================================================
     */

    @Transactional
    public SupplyOfferResponse publishOffer(
            UUID supplierId,
            UUID offerId
    ) {

        SupplyOffer offer =
                getSupplierOffer(
                        supplierId,
                        offerId
                );

        offer.setStatus(
                SupplyOffer.SupplyOfferStatus.ACTIVE
        );

        offer.setAvailableForOrder(true);

        SupplyOffer updated =
                offerRepository.save(offer);

        return offerMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * PAUSE
     * ==========================================================
     */

    @Transactional
    public SupplyOfferResponse pauseOffer(
            UUID supplierId,
            UUID offerId
    ) {

        SupplyOffer offer =
                getSupplierOffer(
                        supplierId,
                        offerId
                );

        offer.setStatus(
                SupplyOffer.SupplyOfferStatus.PAUSED
        );

        offer.setAvailableForOrder(false);

        SupplyOffer updated =
                offerRepository.save(offer);

        return offerMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * DISCONTINUE
     * ==========================================================
     */

    @Transactional
    public SupplyOfferResponse discontinueOffer(
            UUID supplierId,
            UUID offerId
    ) {

        SupplyOffer offer =
                getSupplierOffer(
                        supplierId,
                        offerId
                );

        offer.setStatus(
                SupplyOffer.SupplyOfferStatus.DISCONTINUED
        );

        offer.setAvailableForOrder(false);

        SupplyOffer updated =
                offerRepository.save(offer);

        return offerMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * DELETE
     * ==========================================================
     */

    @Transactional
    public void deleteOffer(
            UUID supplierId,
            UUID offerId
    ) {

        SupplyOffer offer =
                getSupplierOffer(
                        supplierId,
                        offerId
                );

        offerRepository.delete(offer);
    }


    /*
     * ==========================================================
     * INTERNAL
     * ==========================================================
     */

    private SupplyOffer getEntity(
            UUID offerId
    ) {

        return offerRepository
                .findById(offerId)
                .orElseThrow(() ->
                        new SupplyOfferNotFoundException(
                                offerId
                        )
                );
    }


    private SupplyOffer getSupplierOffer(
            UUID supplierId,
            UUID offerId
    ) {

        return offerRepository
                .findById(offerId)
                .filter(offer ->
                        offer.getSupplierId()
                                .equals(supplierId)
                )
                .orElseThrow(() ->
                        new SupplyOfferNotFoundException(
                                offerId
                        )
                );
    }


    private void ensureSupplierExists(
            UUID supplierId
    ) {

        if (!supplierRepository.existsById(supplierId)) {

            throw new SupplierNotFoundException(
                    supplierId
            );
        }
    }


    private void ensureProductExists(
            UUID productId
    ) {

        if (!productServiceClient.productExists(
                productId
        )) {

            throw new IllegalArgumentException(
                    "Product does not exist"
            );
        }
    }


    private void ensureOfferDoesNotExist(
            UUID supplierId,
            UUID productId
    ) {

        if (
                offerRepository
                        .existsBySupplierIdAndProductId(
                                supplierId,
                                productId
                        )
        ) {

            throw new IllegalArgumentException(
                    "Supplier already has a supply offer for this product"
            );
        }
    }


    private void validateQuantities(
            Integer minimum,
            Integer maximum
    ) {

        if (minimum == null || minimum < 1) {

            throw new IllegalArgumentException(
                    "Minimum order quantity must be at least 1"
            );
        }

        if (
                maximum != null
                        && maximum < minimum
        ) {

            throw new IllegalArgumentException(
                    "Maximum order quantity cannot be less than minimum order quantity"
            );
        }
    }
}