package org.tradepulse.inventory_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.tradepulse.inventory_service.Inventory;
import org.tradepulse.inventory_service.InventoryStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InventoryRepository extends JpaRepository<Inventory, UUID> {

    /*
     * Find inventory by product
     */
    List<Inventory> findByProductId(UUID productId);

    /*
     * Find inventory by shop
     */
    List<Inventory> findByShopId(UUID shopId);

    /*
     * Find a single inventory record for a shop/product pair
     */
    Optional<Inventory> findByShopIdAndProductId(
            UUID shopId,
            UUID productId
    );

    /*
     * Prevent duplicate inventory records
     */
    boolean existsByShopIdAndProductId(
            UUID shopId,
            UUID productId
    );

    /*
     * Find by status
     */
    List<Inventory> findByStatus(InventoryStatus status);

    /*
     * Low stock inventory
     */
    @Query("""
            SELECT i
            FROM Inventory i
            WHERE i.quantity <= i.reorderLevel
            """)
    List<Inventory> findLowStockInventories();

    /*
     * Out of stock
     */
    List<Inventory> findByQuantity(Integer quantity);

}
