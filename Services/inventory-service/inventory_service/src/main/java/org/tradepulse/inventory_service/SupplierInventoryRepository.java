package org.tradepulse.inventory_service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SupplierInventoryRepository
        extends JpaRepository<SupplierInventory, UUID> {

    Optional<SupplierInventory> findBySupplierIdAndProductId(
            UUID supplierId,
            UUID productId
    );
}