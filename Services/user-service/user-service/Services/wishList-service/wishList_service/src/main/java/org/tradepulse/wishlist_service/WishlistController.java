package org.tradepulse.wishlist_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.wishlist_service.RecentlyViewedResponse;
import org.tradepulse.wishlist_service.WishlistResponse;
import org.tradepulse.wishlist_service.WishlistService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    /**
     * Replace this with your JWT helper.
     */
    private UUID currentUser() {
        return SecurityUtils.getCurrentUserId();
    }

    @GetMapping
    public ResponseEntity<WishlistResponse> getWishlist() {

        return ResponseEntity.ok(
                wishlistService.getWishlist(currentUser())
        );
    }

    @PostMapping("/items")
    public ResponseEntity<WishlistResponse> addWishlistItem(
            @Valid @RequestBody AddWishlistItemRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        wishlistService.addWishlistItem(
                                currentUser(),
                                request
                        )
                );
    }

    @DeleteMapping("/items/{wishlistItemId}")
    public ResponseEntity<Void> removeWishlistItem(
            @PathVariable UUID wishlistItemId) {

        wishlistService.removeWishlistItem(
                currentUser(),
                wishlistItemId
        );

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearWishlist() {

        wishlistService.clearWishlist(currentUser());

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/saved")
    public ResponseEntity<WishlistResponse> saveForLater(
            @Valid @RequestBody SaveForLaterRequest request) {

        return ResponseEntity.ok(
                wishlistService.saveForLater(
                        currentUser(),
                        request
                )
        );
    }

    @DeleteMapping("/saved/{savedItemId}")
    public ResponseEntity<Void> removeSavedItem(
            @PathVariable UUID savedItemId) {

        wishlistService.removeSavedItem(
                currentUser(),
                savedItemId
        );

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/shops/{shopId}/follow")
    public ResponseEntity<Void> followShop(
            @PathVariable UUID shopId) {

        wishlistService.followShop(
                currentUser(),
                shopId
        );

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/shops/{shopId}/follow")
    public ResponseEntity<Void> unfollowShop(
            @PathVariable UUID shopId) {

        wishlistService.unfollowShop(
                currentUser(),
                shopId
        );

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/brands/{brandId}/follow")
    public ResponseEntity<Void> followBrand(
            @PathVariable UUID brandId) {

        wishlistService.followBrand(
                currentUser(),
                brandId
        );

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/brands/{brandId}/follow")
    public ResponseEntity<Void> unfollowBrand(
            @PathVariable UUID brandId) {

        wishlistService.unfollowBrand(
                currentUser(),
                brandId
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/items/{wishlistItemId}/price-alert")
    public ResponseEntity<Void> updatePriceAlert(
            @PathVariable UUID wishlistItemId,
            @Valid @RequestBody AlertUpdateRequest request) {

        wishlistService.updatePriceAlert(
                currentUser(),
                wishlistItemId,
                request
        );

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/items/{wishlistItemId}/stock-alert")
    public ResponseEntity<Void> updateStockAlert(
            @PathVariable UUID wishlistItemId,
            @Valid @RequestBody AlertUpdateRequest request) {

        wishlistService.updateStockAlert(
                currentUser(),
                wishlistItemId,
                request
        );

        return ResponseEntity.ok().build();
    }

    @PostMapping("/recently-viewed")
    public ResponseEntity<Void> addRecentlyViewed(
            @Valid @RequestBody RecentlyViewedRequest request) {

        wishlistService.addRecentlyViewed(
                currentUser(),
                request
        );

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/recently-viewed")
    public ResponseEntity<List<RecentlyViewedResponse>> getRecentlyViewed() {

        return ResponseEntity.ok(
                wishlistService.getRecentlyViewed(
                        currentUser()
                )
        );
    }
}
