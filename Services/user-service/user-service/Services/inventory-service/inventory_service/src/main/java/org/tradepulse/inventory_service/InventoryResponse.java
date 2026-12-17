package org.tradepulse.inventory_service;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryResponse {

    private UUID id;

    private UUID productId;

    private UUID shopId;

    private Integer quantity;

    private Integer reservedQuantity;

    private Integer availableQuantity;

    private BigDecimal sellingPrice;

    private BigDecimal costPrice;

    private Integer reorderLevel;

    private String warehouseLocation;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
