package org.tradepulse.supplier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.supplier_service.SupplierShop;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SupplierShopRepository
        extends JpaRepository<SupplierShop, UUID> {


    /*
     * ==========================================================
     * SUPPLIER
     * ==========================================================
     */

    Page<SupplierShop> findBySupplierId(
            UUID supplierId,
            Pageable pageable
    );


    List<SupplierShop> findBySupplierId(
            UUID supplierId
    );


    /*
     * ==========================================================
     * SHOP
     * ==========================================================
     */

    Page<SupplierShop> findByShopId(
            UUID shopId,
            Pageable pageable
    );


    List<SupplierShop> findByShopId(
            UUID shopId
    );


    /*
     * ==========================================================
     * SUPPLIER + SHOP
     * ==========================================================
     */

    Optional<SupplierShop>
    findBySupplierIdAndShopId(
            UUID supplierId,
            UUID shopId
    );


    boolean existsBySupplierIdAndShopId(
            UUID supplierId,
            UUID shopId
    );


    /*
     * ==========================================================
     * STATUS
     * ==========================================================
     */

    Page<SupplierShop> findBySupplierIdAndStatus(
            UUID supplierId,
            SupplierShop.SupplierShopStatus status,
            Pageable pageable
    );


    Page<SupplierShop> findByShopIdAndStatus(
            UUID shopId,
            SupplierShop.SupplierShopStatus status,
            Pageable pageable
    );

    long countBySupplierIdAndStatus(
            UUID supplierId,
            SupplierShop.SupplierShopStatus status
    );
}
