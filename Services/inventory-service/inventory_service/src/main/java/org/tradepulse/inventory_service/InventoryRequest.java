package org.tradepulse.inventory_service;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryRequest {

    @NotNull
    private UUID productId;

    @NotNull
    private UUID shopId;

    @NotNull
    @Min(0)
    private Integer quantity;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal sellingPrice;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal costPrice;

    @NotNull
    @Min(0)
    private Integer reorderLevel;

    @Size(max = 100)
    private String warehouseLocation;
}
