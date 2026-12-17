package org.tradepulse.inventory_service;

import java.util.List;
import java.util.UUID;

public interface InventoryService {

    /*
     * CRUD
     */

    List<InventoryResponse> getAllInventories();

    InventoryResponse getInventoryById(UUID inventoryId);

    List<InventorySummaryResponse> getInventoryByProduct(UUID productId);

    List<InventorySummaryResponse> getInventoryByShop(UUID shopId);

    InventoryResponse createInventory(InventoryRequest request);

    InventoryResponse updateInventory(
            UUID inventoryId,
            InventoryRequest request
    );

    void deleteInventory(UUID inventoryId);

    /*
     * Stock Operations
     */

    InventoryResponse increaseStock(
            UUID inventoryId,
            StockIncreaseRequest request
    );

    InventoryResponse decreaseStock(
            UUID inventoryId,
            StockDecreaseRequest request
    );

    InventoryResponse reserveStock(
            UUID inventoryId,
            StockReservationRequest request
    );

    InventoryResponse releaseReservedStock(
            UUID inventoryId,
            StockReleaseRequest request
    );

    InventoryResponse adjustStock(
            UUID inventoryId,
            StockAdjustmentRequest request
    );

    /*
     * Reports
     */

    List<InventorySummaryResponse> getLowStockInventories();

}
