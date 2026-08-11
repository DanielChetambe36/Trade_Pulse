package org.tradepulse.inventory_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.inventory_service.StockMovement;
import org.tradepulse.inventory_service.MovementType;

import java.util.List;
import java.util.UUID;

public interface StockMovementRepository
        extends JpaRepository<StockMovement, UUID> {

    /*
     * History for an inventory item
     */
    List<StockMovement> findByInventoryIdOrderByCreatedAtDesc(
            UUID inventoryId
    );

    /*
     * Filter movement type
     */
    List<StockMovement> findByMovementTypeOrderByCreatedAtDesc(
            MovementType movementType
    );

    /*
     * History by user
     */
    List<StockMovement> findByPerformedByOrderByCreatedAtDesc(
            UUID performedBy
    );

}