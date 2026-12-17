package org.tradepulse.wishlist_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.wishlist_service.SavedItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SavedItemRepository extends JpaRepository<SavedItem, UUID> {

    List<SavedItem> findByWishlistId(UUID wishlistId);

    Optional<SavedItem> findByWishlistIdAndProductId(
            UUID wishlistId,
            UUID productId
    );

    boolean existsByWishlistIdAndProductId(
            UUID wishlistId,
            UUID productId
    );
}
