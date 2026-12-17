package org.tradepulse.wishlist_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.wishlist_service.WishlistItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, UUID> {

    List<WishlistItem> findByWishlistId(UUID wishlistId);

    Optional<WishlistItem> findByWishlistIdAndProductId(
            UUID wishlistId,
            UUID productId
    );

    boolean existsByWishlistIdAndProductId(
            UUID wishlistId,
            UUID productId
    );

    void deleteByWishlistIdAndProductId(
            UUID wishlistId,
            UUID productId
    );
}
