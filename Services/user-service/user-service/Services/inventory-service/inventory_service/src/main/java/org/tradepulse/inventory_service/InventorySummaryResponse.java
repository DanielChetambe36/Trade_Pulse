package org.tradepulse.inventory_service;

import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventorySummaryResponse {

    private UUID id;

    private UUID productId;

    private UUID shopId;

    private Integer availableQuantity;

    private BigDecimal sellingPrice;

    private String status;
}
