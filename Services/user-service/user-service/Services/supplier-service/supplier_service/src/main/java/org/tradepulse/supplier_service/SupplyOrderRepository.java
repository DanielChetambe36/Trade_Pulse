package org.tradepulse.supplier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.supplier_service.SupplyOrder;

import java.util.UUID;

public interface SupplyOrderRepository
        extends JpaRepository<SupplyOrder, UUID> {

    boolean existsByOrderNumber(
            String orderNumber
    );

    Page<SupplyOrder> findBySupplierId(
            UUID supplierId,
            Pageable pageable
    );

    Page<SupplyOrder> findByShopId(
            UUID shopId,
            Pageable pageable
    );

    Page<SupplyOrder> findBySupplyOfferId(
            UUID supplyOfferId,
            Pageable pageable
    );

    Page<SupplyOrder> findBySupplierIdAndStatus(
            UUID supplierId,
            SupplyOrder.SupplyOrderStatus status,
            Pageable pageable
    );

    Page<SupplyOrder> findByShopIdAndStatus(
            UUID shopId,
            SupplyOrder.SupplyOrderStatus status,
            Pageable pageable
    );
}