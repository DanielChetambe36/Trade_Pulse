package org.tradepulse.supplier_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(
        name = "inventory-service",
        url = "${services.inventory-service.url}",
        configuration = FeignClientConfig.class
)
public interface InventoryServiceClient {

    @GetMapping("/inventory/{inventoryId}")
    InventoryResponse getInventory(
            @PathVariable UUID inventoryId
    );


    @GetMapping("/inventory/product/{productId}")
    InventoryResponse getInventoryByProduct(
            @PathVariable UUID productId
    );


    @GetMapping("/inventory/shop/{shopId}")
    InventoryResponse getInventoryByShop(
            @PathVariable UUID shopId
    );


    @PostMapping("/inventory/{inventoryId}/increase")
    InventoryResponse increaseStock(
            @PathVariable UUID inventoryId,
            @RequestBody StockAdjustmentRequest request
    );


    @PostMapping("/inventory/{inventoryId}/decrease")
    InventoryResponse decreaseStock(
            @PathVariable UUID inventoryId,
            @RequestBody StockAdjustmentRequest request
    );

    /*
     * ==========================================================
     * SUPPLIER STOCK RESERVATION
     * ==========================================================
     */

    @PostMapping("/inventory/supplier/{supplierId}/reserve")
    StockReservationResponse reserveSupplierStock(
            @PathVariable UUID supplierId,
            @RequestBody StockReservationRequest request
    );


    @PostMapping(
            "/inventory/supplier/{supplierId}/reservations/{reservationId}/release"
    )
    StockReservationResponse releaseSupplierStock(
            @PathVariable UUID supplierId,
            @PathVariable UUID reservationId
    );


    @PostMapping(
            "/inventory/supplier/{supplierId}/reservations/{reservationId}/confirm"
    )
    StockReservationResponse confirmSupplierStock(
            @PathVariable UUID supplierId,
            @PathVariable UUID reservationId
    );


    /*
     * ==========================================================
     * SHOP STOCK RECEIVING
     * ==========================================================
     */

    @PostMapping("/inventory/shop/{shopId}/receive")
    InventoryResponse receiveShopStock(
            @PathVariable UUID shopId,
            @RequestBody StockReceiptRequest request
    );



    record InventoryResponse(
            UUID id,
            UUID productId,
            UUID shopId,
            Integer quantity,
            Integer availableQuantity,
            Integer reservedQuantity,
            String status
    ) {}


    record StockAdjustmentRequest(
            Integer quantity,
            String reason,
            UUID referenceId
    ) {}

    record StockReservationRequest(
            UUID productId,
            Integer quantity,
            UUID referenceId,
            String referenceType
    ) {}


    record StockReservationResponse(
            UUID reservationId,
            UUID supplierId,
            UUID productId,
            Integer quantity,
            String status
    ) {}


    record StockReceiptRequest(
            UUID productId,
            Integer quantity,
            UUID referenceId,
            String referenceType
    ) {}
}
