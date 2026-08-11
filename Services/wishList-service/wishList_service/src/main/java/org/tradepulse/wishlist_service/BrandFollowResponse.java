package org.tradepulse.wishlist_service;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandFollowResponse {

    private UUID id;

    private UUID brandId;

    private LocalDateTime followedAt;
}
