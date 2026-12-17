package org.tradepulse.wishlist_service;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopFollowResponse {

    private UUID id;

    private UUID shopId;

    private LocalDateTime followedAt;
}
