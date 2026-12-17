package org.tradepulse.wishlist_service;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecentlyViewedRequest {

    @NotNull
    private UUID productId;
}
