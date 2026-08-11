package org.tradepulse.wishlist_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.tradepulse.wishlist_service.ProductClient;

import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class WishlistMapper {

    private final ProductClient productClient;

    public WishlistResponse toWishlistResponse(
            Wishlist wishlist,
            List<FollowedShop> followedShops,
            List<FollowedBrand> followedBrands,
            List<RecentlyViewed> recentlyViewed
    ) {

        return WishlistResponse.builder()
                .id(wishlist.getId())
                .userId(wishlist.getUserId())
                .createdAt(wishlist.getCreatedAt())
                .updatedAt(wishlist.getUpdatedAt())

                .items(
                        wishlist.getItems()
                                .stream()
                                .map(this::toWishlistItemResponse)
                                .toList()
                )

                .savedItems(
                        wishlist.getSavedItems()
                                .stream()
                                .map(this::toSavedItemResponse)
                                .toList()
                )

                .followedShops(
                        followedShops == null
                                ? Collections.emptyList()
                                : followedShops.stream()
                                  .map(this::toShopFollowResponse)
                                  .toList()
                )

                .followedBrands(
                        followedBrands == null
                                ? Collections.emptyList()
                                : followedBrands.stream()
                                  .map(this::toBrandFollowResponse)
                                  .toList()
                )

                .recentlyViewed(
                        recentlyViewed == null
                                ? Collections.emptyList()
                                : recentlyViewed.stream()
                                  .map(this::toRecentlyViewedResponse)
                                  .toList()
                )

                .build();
    }

    public WishlistItemResponse toWishlistItemResponse(
            WishlistItem item
    ) {

        ProductResponse product =
                productClient.getProduct(item.getProductId());

        return WishlistItemResponse.builder()
                .id(item.getId())
                .productId(item.getProductId())
                .quantity(item.getQuantity())
                .priceAlertEnabled(item.getPriceAlertEnabled())
                .stockAlertEnabled(item.getStockAlertEnabled())
                .createdAt(item.getCreatedAt())
                .product(product)
                .build();
    }

    public SavedItemResponse toSavedItemResponse(
            SavedItem item
    ) {

        ProductResponse product =
                productClient.getProduct(item.getProductId());

        return SavedItemResponse.builder()
                .id(item.getId())
                .productId(item.getProductId())
                .createdAt(item.getCreatedAt())
                .product(product)
                .build();
    }

    public RecentlyViewedResponse toRecentlyViewedResponse(
            RecentlyViewed viewed
    ) {

        ProductResponse product =
                productClient.getProduct(viewed.getProductId());

        return RecentlyViewedResponse.builder()
                .id(viewed.getId())
                .productId(viewed.getProductId())
                .viewedAt(viewed.getViewedAt())
                .product(product)
                .build();
    }

    public ShopFollowResponse toShopFollowResponse(
            FollowedShop shop
    ) {

        return ShopFollowResponse.builder()
                .id(shop.getId())
                .shopId(shop.getShopId())
                .followedAt(shop.getFollowedAt())
                .build();
    }

    public BrandFollowResponse toBrandFollowResponse(
            FollowedBrand brand
    ) {

        return BrandFollowResponse.builder()
                .id(brand.getId())
                .brandId(brand.getBrandId())
                .followedAt(brand.getFollowedAt())
                .build();
    }
}
