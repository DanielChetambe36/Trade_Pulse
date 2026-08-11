package org.tradepulse.supplier_service;

import feign.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.tradepulse.supplier_service.SupplyOffer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SupplyOfferRepository
        extends JpaRepository<SupplyOffer, UUID> {

    /*
     * ==========================================================
     * SUPPLIER
     * ==========================================================
     */

    Page<SupplyOffer> findBySupplierId(
            UUID supplierId,
            Pageable pageable
    );

    List<SupplyOffer> findBySupplierId(
            UUID supplierId
    );


    /*
     * ==========================================================
     * PRODUCT
     * ==========================================================
     */

    Page<SupplyOffer> findByProductId(
            UUID productId,
            Pageable pageable
    );

    List<SupplyOffer> findByProductId(
            UUID productId
    );


    /*
     * ==========================================================
     * SUPPLIER + PRODUCT
     * ==========================================================
     */

    Optional<SupplyOffer>
    findBySupplierIdAndProductId(
            UUID supplierId,
            UUID productId
    );


    boolean existsBySupplierIdAndProductId(
            UUID supplierId,
            UUID productId
    );


    /*
     * ==========================================================
     * STATUS
     * ==========================================================
     */

    Page<SupplyOffer> findByStatus(
            SupplyOffer.SupplyOfferStatus status,
            Pageable pageable
    );


    /*
     * ==========================================================
     * ACTIVE OFFERS
     * ==========================================================
     */

    Page<SupplyOffer>
    findByStatusAndAvailableForOrderTrue(
            SupplyOffer.SupplyOfferStatus status,
            Pageable pageable
    );


    /*
     * ==========================================================
     * DISCOVERY
     * ==========================================================
     */

    Page<SupplyOffer>
    findByProductIdAndStatusAndAvailableForOrderTrue(
            UUID productId,
            SupplyOffer.SupplyOfferStatus status,
            Pageable pageable
    );

    @Query("""
        SELECT o
        FROM SupplyOffer o
        WHERE o.productId = :productId
          AND o.status = org.tradepulse.supplier_service.SupplyOffer$SupplyOfferStatus.ACTIVE
          AND o.availableForOrder = true
          AND o.availableQuantity > 0
        ORDER BY o.wholesalePrice ASC
    """)
    Page<SupplyOffer> findAvailableOffersForProduct(
            @Param("productId") UUID productId,
            Pageable pageable
    );


    @Query("""
        SELECT o
        FROM SupplyOffer o
        WHERE o.productId = :productId
          AND o.status = org.tradepulse.supplier_service.SupplyOffer$SupplyOfferStatus.ACTIVE
          AND o.availableForOrder = true
          AND o.availableQuantity >= :quantity
        ORDER BY o.wholesalePrice ASC
    """)
    Page<SupplyOffer> findOffersAbleToSupplyQuantity(
            @Param("productId") UUID productId,
            @Param("quantity") Integer quantity,
            Pageable pageable
    );


    @Query("""
        SELECT o
        FROM SupplyOffer o
        WHERE o.supplierId = :supplierId
          AND o.status = org.tradepulse.supplier_service.SupplyOffer$SupplyOfferStatus.ACTIVE
          AND o.availableForOrder = true
        ORDER BY o.createdAt DESC
    """)
    Page<SupplyOffer> findActiveSupplierOffers(
            @Param("supplierId") UUID supplierId,
            Pageable pageable
    );
}
