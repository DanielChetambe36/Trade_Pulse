package org.tradePulse.cartService;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddCartItemRequest {

    @NotNull
    private UUID productId;

    @NotNull
    private UUID shopId;

    @NotNull
    private UUID sellerId;

    @NotNull
    @Min(1)
    private Integer quantity;

    private String variant;

}
