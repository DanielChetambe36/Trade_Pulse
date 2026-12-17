package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.dto.supplier.SupplierSummaryResponse;
import org.tradepulse.supplier_service.ProductSupplierResponse;
import org.tradepulse.supplier_service.SupplyOffer;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierShop;
import org.tradepulse.supplier_service.SupplyOfferMapper;
import org.tradepulse.supplier_service.SupplierMapper;
import org.tradepulse.supplier_service.SupplyOfferRepository;
import org.tradepulse.supplier_service.SupplierRepository;
import org.tradepulse.supplier_service.SupplierShopRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierDiscoveryService {

    private final SupplierRepository supplierRepository;

    private final SupplyOfferRepository supplyOfferRepository;

    private final SupplierShopRepository supplierShopRepository;

    private final SupplierMapper supplierMapper;

    private final SupplyOfferMapper supplyOfferMapper;

    private final SupplierShopMapper supplierShopMapper;


    /*
     * ==========================================================
     * ALL ACTIVE SUPPLIERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierSummaryResponse> getSuppliers(
            Pageable pageable
    ) {

        return supplierRepository
                .findByActiveTrue(pageable)
                .map(this::toSummary);
    }


    /*
     * ==========================================================
     * VERIFIED SUPPLIERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierSummaryResponse> getVerifiedSuppliers(
            Pageable pageable
    ) {

        return supplierRepository
                .findByActiveTrueAndVerifiedTrue(
                        pageable
                )
                .map(this::toSummary);
    }


    /*
     * ==========================================================
     * SEARCH SUPPLIERS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierSummaryResponse> searchSuppliers(
            String query,
            Pageable pageable
    ) {

        if (query == null || query.isBlank()) {

            return getSuppliers(pageable);
        }

        return supplierRepository
                .search(
                        query.trim(),
                        pageable
                )
                .map(this::toSummary);
    }


    /*
     * ==========================================================
     * SUPPLIERS BY CITY
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierSummaryResponse> getSuppliersByCity(
            String city,
            Pageable pageable
    ) {

        return supplierRepository
                .findByCityIgnoreCase(
                        city,
                        pageable
                )
                .map(this::toSummary);
    }


    /*
     * ==========================================================
     * SUPPLIERS BY COUNTRY
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierSummaryResponse> getSuppliersByCountry(
            String country,
            Pageable pageable
    ) {

        return supplierRepository
                .findByCountryIgnoreCase(
                        country,
                        pageable
                )
                .map(this::toSummary);
    }


    /*
     * ==========================================================
     * PRODUCT SUPPLIERS
     *
     * "Who can supply this product?"
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<ProductSupplierResponse>
    getSuppliersForProduct(
            UUID productId,
            Pageable pageable
    ) {

        return supplyOfferRepository
                .findAvailableOffersForProduct(
                        productId,
                        pageable
                )
                .map(this::toProductSupplier);
    }


    /*
     * ==========================================================
     * PRODUCT SUPPLIERS FOR QUANTITY
     *
     * "Who can supply 100 units?"
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<ProductSupplierResponse>
    getSuppliersForProductQuantity(
            UUID productId,
            Integer quantity,
            Pageable pageable
    ) {

        if (quantity == null || quantity < 1) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        return supplyOfferRepository
                .findOffersAbleToSupplyQuantity(
                        productId,
                        quantity,
                        pageable
                )
                .map(this::toProductSupplier);
    }


    /*
     * ==========================================================
     * SUPPLIER PRODUCTS
     *
     * "What can this supplier supply?"
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplyOffer> getSupplierOffers(
            UUID supplierId,
            Pageable pageable
    ) {

        ensureSupplierExists(supplierId);

        return supplyOfferRepository
                .findActiveSupplierOffers(
                        supplierId,
                        pageable
                );
    }


    /*
     * ==========================================================
     * SHOP SUPPLIERS
     *
     * "Which suppliers currently serve this shop?"
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierShop> getShopSuppliers(
            UUID shopId,
            Pageable pageable
    ) {

        return supplierShopRepository
                .findByShopIdAndStatus(
                        shopId,
                        SupplierShop.SupplierShopStatus.ACTIVE,
                        pageable
                );
    }


    /*
     * ==========================================================
     * SUPPLIER SUMMARY
     * ==========================================================
     */

    private SupplierSummaryResponse toSummary(
            Supplier supplier
    ) {

        long totalShops =
                supplierShopRepository
                        .countBySupplierIdAndStatus(
                                supplier.getId(),
                                SupplierShop.SupplierShopStatus.ACTIVE
                        );

        return SupplierSummaryResponse.builder()
                .id(supplier.getId())
                .businessName(
                        supplier.getBusinessName()
                )
                .displayName(
                        supplier.getDisplayName()
                )
                .logoUrl(
                        supplier.getLogoUrl()
                )
                .city(
                        supplier.getCity()
                )
                .country(
                        supplier.getCountry()
                )
                .verified(
                        supplier.getVerified()
                )
                .active(
                        supplier.getActive()
                )
                .rating(
                        supplier.getRating()
                )
                .totalShops(
                        (int) totalShops
                )
                .build();
    }


    /*
     * ==========================================================
     * PRODUCT SUPPLIER RESPONSE
     * ==========================================================
     */

    private ProductSupplierResponse toProductSupplier(
            SupplyOffer offer
    ) {

        Supplier supplier =
                supplierRepository
                        .findById(
                                offer.getSupplierId()
                        )
                        .orElse(null);

        SupplierShop preferredRelationship = null;

        /*
         * We can later optimize preferred-supplier lookup.
         */

        return ProductSupplierResponse.builder()
                .supplierId(
                        offer.getSupplierId()
                )
                .productId(
                        offer.getProductId()
                )
                .supplierName(
                        supplier != null
                                ? supplier.getDisplayName()
                                : null
                )
                .supplierLogoUrl(
                        supplier != null
                                ? supplier.getLogoUrl()
                                : null
                )
                .verified(
                        supplier != null
                                && Boolean.TRUE.equals(
                                supplier.getVerified()
                        )
                )
                .preferredSupplier(
                        preferredRelationship != null
                                && Boolean.TRUE.equals(
                                preferredRelationship
                                        .getPreferredSupplier()
                        )
                )
                .wholesalePrice(
                        offer.getWholesalePrice()
                )
                .currency(
                        offer.getCurrency()
                )
                .minimumOrderQuantity(
                        offer.getMinimumOrderQuantity()
                )
                .availableQuantity(
                        offer.getAvailableQuantity()
                )
                .leadTimeDays(
                        offer.getLeadTimeDays()
                )
                .availableForOrder(
                        offer.getAvailableForOrder()
                )
                .status(
                        offer.getStatus().name()
                )
                .build();
    }


    /*
     * ==========================================================
     * SUPPLIER EXISTENCE
     * ==========================================================
     */

    private void ensureSupplierExists(
            UUID supplierId
    ) {

        if (!supplierRepository.existsById(
                supplierId
        )) {

            throw new IllegalArgumentException(
                    "Supplier not found: " + supplierId
            );
        }
    }

    @Transactional(readOnly = true)
    public Page<SupplierShopResponse> getShopSuppliers(
            UUID shopId,
            Pageable pageable
    ) {

        return supplierShopRepository
                .findByShopIdAndStatus(
                        shopId,
                        SupplierShop.SupplierShopStatus.ACTIVE,
                        pageable
                )
                .map(
                        supplierShopMapper::toResponse
                );
    }
}