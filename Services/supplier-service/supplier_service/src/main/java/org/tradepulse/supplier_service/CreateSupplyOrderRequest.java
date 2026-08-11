package org.tradepulse.supplier_service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSupplyOrderRequest {

    @NotNull
    private UUID supplierId;

    @NotNull
    private UUID shopId;

    @NotNull
    private UUID supplyOfferId;

    @NotNull
    @Min(1)
    private Integer quantity;
}