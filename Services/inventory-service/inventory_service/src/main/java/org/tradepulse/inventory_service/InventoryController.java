package org.tradepulse.inventory_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.inventory_service.InventoryService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    /*
     * ==========================================================
     * CRUD
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<List<InventoryResponse>> getAllInventories() {

        return ResponseEntity.ok(
                inventoryService.getAllInventories()
        );
    }

    @GetMapping("/{inventoryId}")
    public ResponseEntity<InventoryResponse> getInventory(
            @PathVariable UUID inventoryId) {

        return ResponseEntity.ok(
                inventoryService.getInventoryById(inventoryId)
        );
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<InventorySummaryResponse>> getInventoryByProduct(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                inventoryService.getInventoryByProduct(productId)
        );
    }

    @GetMapping("/shop/{shopId}")
    public ResponseEntity<List<InventorySummaryResponse>> getInventoryByShop(
            @PathVariable UUID shopId) {

        return ResponseEntity.ok(
                inventoryService.getInventoryByShop(shopId)
        );
    }

    @PostMapping
    public ResponseEntity<InventoryResponse> createInventory(
            @Valid @RequestBody InventoryRequest request) {

        InventoryResponse response =
                inventoryService.createInventory(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{inventoryId}")
    public ResponseEntity<InventoryResponse> updateInventory(
            @PathVariable UUID inventoryId,
            @Valid @RequestBody InventoryRequest request) {

        return ResponseEntity.ok(
                inventoryService.updateInventory(
                        inventoryId,
                        request
                )
        );
    }

    @DeleteMapping("/{inventoryId}")
    public ResponseEntity<Void> deleteInventory(
            @PathVariable UUID inventoryId) {

        inventoryService.deleteInventory(inventoryId);

        return ResponseEntity.noContent().build();
    }

    /*
     * ==========================================================
     * Stock Operations
     * ==========================================================
     */

    @PostMapping("/{inventoryId}/increase")
    public ResponseEntity<InventoryResponse> increaseStock(
            @PathVariable UUID inventoryId,
            @Valid @RequestBody StockIncreaseRequest request) {

        return ResponseEntity.ok(
                inventoryService.increaseStock(
                        inventoryId,
                        request
                )
        );
    }

    @PostMapping("/{inventoryId}/decrease")
    public ResponseEntity<InventoryResponse> decreaseStock(
            @PathVariable UUID inventoryId,
            @Valid @RequestBody StockDecreaseRequest request) {

        return ResponseEntity.ok(
                inventoryService.decreaseStock(
                        inventoryId,
                        request
                )
        );
    }

    @PostMapping("/{inventoryId}/reserve")
    public ResponseEntity<InventoryResponse> reserveStock(
            @PathVariable UUID inventoryId,
            @Valid @RequestBody StockReservationRequest request) {

        return ResponseEntity.ok(
                inventoryService.reserveStock(
                        inventoryId,
                        request
                )
        );
    }

    @PostMapping("/{inventoryId}/release")
    public ResponseEntity<InventoryResponse> releaseReservedStock(
            @PathVariable UUID inventoryId,
            @Valid @RequestBody StockReleaseRequest request) {

        return ResponseEntity.ok(
                inventoryService.releaseReservedStock(
                        inventoryId,
                        request
                )
        );
    }

    @PostMapping("/{inventoryId}/adjust")
    public ResponseEntity<InventoryResponse> adjustStock(
            @PathVariable UUID inventoryId,
            @Valid @RequestBody StockAdjustmentRequest request) {

        return ResponseEntity.ok(
                inventoryService.adjustStock(
                        inventoryId,
                        request
                )
        );
    }

    /*
     * ==========================================================
     * Reports
     * ==========================================================
     */

    @GetMapping("/low-stock")
    public ResponseEntity<List<InventorySummaryResponse>> getLowStock() {

        return ResponseEntity.ok(
                inventoryService.getLowStockInventories()
        );
    }
}
