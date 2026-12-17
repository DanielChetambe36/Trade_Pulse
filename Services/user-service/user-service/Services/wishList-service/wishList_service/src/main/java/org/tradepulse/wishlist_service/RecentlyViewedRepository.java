package org.tradepulse.wishlist_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.wishlist_service.RecentlyViewed;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RecentlyViewedRepository extends JpaRepository<RecentlyViewed, UUID> {

    List<RecentlyViewed> findByUserIdOrderByViewedAtDesc(UUID userId);

    Optional<RecentlyViewed> findByUserIdAndProductId(
            UUID userId,
            UUID productId
    );

    boolean existsByUserIdAndProductId(
            UUID userId,
            UUID productId
    );

    void deleteByUserIdAndProductId(
            UUID userId,
            UUID productId
    );
}
