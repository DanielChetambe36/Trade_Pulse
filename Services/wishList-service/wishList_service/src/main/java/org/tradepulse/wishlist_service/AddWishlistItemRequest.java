package org.tradepulse.wishlist_service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddWishlistItemRequest {

    @NotNull
    private UUID productId;

    @Builder.Default
    @Min(1)
    private Integer quantity = 1;
}
