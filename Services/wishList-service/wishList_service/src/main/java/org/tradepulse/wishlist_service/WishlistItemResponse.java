package org.tradepulse.wishlist_service;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WishlistItemResponse {

    private UUID id;

    private UUID productId;

    private Integer quantity;

    private Boolean priceAlertEnabled;

    private Boolean stockAlertEnabled;

    private LocalDateTime createdAt;

    private ProductResponse product;
}
