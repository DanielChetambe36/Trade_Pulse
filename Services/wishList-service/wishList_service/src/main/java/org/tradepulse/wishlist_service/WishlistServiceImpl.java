package org.tradepulse.wishlist_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.wishlist_service.ProductClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class WishlistServiceImpl implements WishlistService {
    private final WishlistRepository wishlistRepository;
    private final WishlistItemRepository wishlistItemRepository;
    private final SavedItemRepository savedItemRepository;
    private final FollowedShopRepository followedShopRepository;
    private final FollowedBrandRepository followedBrandRepository;
    private final RecentlyViewedRepository recentlyViewedRepository;

    private final ProductClient productClient;
    private final WishlistMapper wishlistMapper;

    @Override
    @Transactional(readOnly = true)
    public WishlistResponse getWishlist(UUID userId) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        return wishlistMapper.toWishlistResponse(
                wishlist,
                followedShopRepository.findByUserId(userId),
                followedBrandRepository.findByUserId(userId),
                recentlyViewedRepository.findByUserIdOrderByViewedAtDesc(userId)
        );
    }

    @Override
    public WishlistResponse addWishlistItem(
            UUID userId,
            AddWishlistItemRequest request) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        wishlistItemRepository
                .findByWishlistIdAndProductId(
                        wishlist.getId(),
                        request.getProductId()
                )
                .ifPresent(item -> {
                    throw new DuplicateResourceException(
                            "Product already exists in wishlist."
                    );
                });

        WishlistItem item = WishlistItem.builder()
                .wishlist(wishlist)
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        wishlist.getItems().add(item);

        wishlistRepository.save(wishlist);

        return getWishlist(userId);
    }

    @Override
    public void removeWishlistItem(
            UUID userId,
            UUID wishlistItemId) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        WishlistItem item = wishlistItemRepository.findById(wishlistItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Wishlist item not found."
                        ));

        if (!item.getWishlist().getId().equals(wishlist.getId())) {

            throw new ResourceNotFoundException(
                    "Wishlist item not found."
            );
        }

        wishlist.getItems().remove(item);

        wishlistRepository.save(wishlist);
    }

    @Override
    public void clearWishlist(UUID userId) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        wishlist.getItems().clear();

        wishlistRepository.save(wishlist);
    }

    @Override
    public WishlistResponse saveForLater(
            UUID userId,
            SaveForLaterRequest request) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        savedItemRepository.findByWishlistIdAndProductId(
                wishlist.getId(),
                request.getProductId()
        ).ifPresent(item -> {
            throw new DuplicateResourceException(
                    "Product is already saved for later."
            );
        });

        SavedItem savedItem = SavedItem.builder()
                .wishlist(wishlist)
                .productId(request.getProductId())
                .build();

        wishlist.getSavedItems().add(savedItem);

        wishlistRepository.save(wishlist);

        return getWishlist(userId);
    }

    @Override
    public void removeSavedItem(
            UUID userId,
            UUID savedItemId) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        SavedItem savedItem = savedItemRepository.findById(savedItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Saved item not found."
                        ));

        if (!savedItem.getWishlist().getId().equals(wishlist.getId())) {
            throw new ResourceNotFoundException(
                    "Saved item not found."
            );
        }

        wishlist.getSavedItems().remove(savedItem);

        wishlistRepository.save(wishlist);
    }

    @Override
    public void followShop(
            UUID userId,
            UUID shopId) {

        if (followedShopRepository.existsByUserIdAndShopId(userId, shopId)) {
            throw new DuplicateResourceException(
                    "Shop already followed."
            );
        }

        followedShopRepository.save(
                FollowedShop.builder()
                        .userId(userId)
                        .shopId(shopId)
                        .build()
        );
    }

    @Override
    public void unfollowShop(
            UUID userId,
            UUID shopId) {

        FollowedShop followedShop =
                followedShopRepository
                        .findByUserIdAndShopId(userId, shopId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Followed shop not found."
                                ));

        followedShopRepository.delete(followedShop);
    }

    @Override
    public void followBrand(
            UUID userId,
            UUID brandId) {

        if (followedBrandRepository.existsByUserIdAndBrandId(userId, brandId)) {
            throw new DuplicateResourceException(
                    "Brand already followed."
            );
        }

        followedBrandRepository.save(
                FollowedBrand.builder()
                        .userId(userId)
                        .brandId(brandId)
                        .build()
        );
    }

    @Override
    public void unfollowBrand(
            UUID userId,
            UUID brandId) {

        FollowedBrand followedBrand =
                followedBrandRepository
                        .findByUserIdAndBrandId(userId, brandId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Followed brand not found."
                                ));

        followedBrandRepository.delete(followedBrand);
    }

    @Override
    public void updatePriceAlert(
            UUID userId,
            UUID wishlistItemId,
            AlertUpdateRequest request) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        WishlistItem item = wishlistItemRepository.findById(wishlistItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Wishlist item not found."
                        ));

        if (!item.getWishlist().getId().equals(wishlist.getId())) {
            throw new ResourceNotFoundException(
                    "Wishlist item not found."
            );
        }

        item.setPriceAlertEnabled(request.getEnabled());

        wishlistItemRepository.save(item);
    }

    @Override
    public void updateStockAlert(
            UUID userId,
            UUID wishlistItemId,
            AlertUpdateRequest request) {

        Wishlist wishlist = getOrCreateWishlist(userId);

        item = getWishlistItem(wishlist, wishlistItemId );

        item.setStockAlertEnabled(request.getEnabled());

        wishlistItemRepository.save(item);
    }

    @Override
    public void addRecentlyViewed(
            UUID userId,
            RecentlyViewedRequest request) {

        recentlyViewedRepository
                .findByUserIdAndProductId(
                        userId,
                        request.getProductId()
                )
                .ifPresent(recentlyViewedRepository::delete);

        RecentlyViewed viewed = RecentlyViewed.builder()
                .userId(userId)
                .productId(request.getProductId())
                .build();

        recentlyViewedRepository.save(viewed);

        List<RecentlyViewed> history =
                recentlyViewedRepository
                        .findByUserIdOrderByViewedAtDesc(userId);

        if (history.size() > 50) {

            history.subList(50, history.size())
                    .forEach(recentlyViewedRepository::delete);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecentlyViewedResponse> getRecentlyViewed(
            UUID userId) {

        return recentlyViewedRepository
                .findByUserIdOrderByViewedAtDesc(userId)
                .stream()
                .map(wishlistMapper::toRecentlyViewedResponse)
                .toList();
    }

    private Wishlist getOrCreateWishlist(UUID userId) {

        return wishlistRepository.findByUserId(userId)
                .orElseGet(() -> wishlistRepository.save(
                        Wishlist.builder()
                                .userId(userId)
                                .build()
                ));
    }

    private WishlistItem getWishlistItem(
            Wishlist wishlist,
            UUID itemId) {

        WishlistItem item = wishlistItemRepository.findById(itemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Wishlist item not found."
                        ));

        if (!item.getWishlist().getId().equals(wishlist.getId())) {
            throw new ResourceNotFoundException(
                    "Wishlist item not found."
            );
        }

        return item;
    }
}
