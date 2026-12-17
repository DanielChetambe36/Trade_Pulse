package org.tradepulse.order_service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequest {

    @NotNull
    private UUID customerId;

    @NotEmpty
    @Valid
    private List<CreateOrderItemRequest> items;

    private String notes;

}
