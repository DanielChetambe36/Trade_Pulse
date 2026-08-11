package org.tradepulse.order_service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderItemRequest {

    @NotNull
    private UUID productId;

    @NotNull
    private UUID shopId;

    @Min(1)
    private Integer quantity;

}