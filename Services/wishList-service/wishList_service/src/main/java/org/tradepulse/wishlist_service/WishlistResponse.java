package org.tradepulse.wishlist_service;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WishlistResponse {

    private UUID id;

    private UUID userId;

    private List<WishlistItemResponse> items;

    private List<SavedItemResponse> savedItems;

    private List<ShopFollowResponse> followedShops;

    private List<BrandFollowResponse> followedBrands;

    private List<RecentlyViewedResponse> recentlyViewed;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
