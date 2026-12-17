package org.tradepulse.wishlist_service;

import java.util.List;
import java.util.UUID;

public interface WishlistService {

    WishlistResponse getWishlist(UUID userId);

    WishlistResponse addWishlistItem(
            UUID userId,
            AddWishlistItemRequest request
    );

    void removeWishlistItem(
            UUID userId,
            UUID wishlistItemId
    );

    void clearWishlist(UUID userId);

    WishlistResponse saveForLater(
            UUID userId,
            SaveForLaterRequest request
    );

    void removeSavedItem(
            UUID userId,
            UUID savedItemId
    );

    void followShop(
            UUID userId,
            UUID shopId
    );

    void unfollowShop(
            UUID userId,
            UUID shopId
    );

    void followBrand(
            UUID userId,
            UUID brandId
    );

    void unfollowBrand(
            UUID userId,
            UUID brandId
    );

    void updatePriceAlert(
            UUID userId,
            UUID wishlistItemId,
            AlertUpdateRequest request
    );

    void updateStockAlert(
            UUID userId,
            UUID wishlistItemId,
            AlertUpdateRequest request
    );

    void addRecentlyViewed(
            UUID userId,
            RecentlyViewedRequest request
    );

    List<RecentlyViewedResponse> getRecentlyViewed(UUID userId);

}
