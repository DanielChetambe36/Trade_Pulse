package org.tradepulse.wishlist_service;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SavedItemResponse {

    private UUID id;

    private UUID productId;

    private LocalDateTime createdAt;

    private ProductResponse product;
}
