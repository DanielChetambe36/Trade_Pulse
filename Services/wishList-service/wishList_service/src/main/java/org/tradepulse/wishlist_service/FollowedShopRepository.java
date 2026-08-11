package org.tradepulse.wishlist_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.wishlist_service.FollowedShop;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FollowedShopRepository extends JpaRepository<FollowedShop, UUID> {

    List<FollowedShop> findByUserId(UUID userId);

    Optional<FollowedShop> findByUserIdAndShopId(
            UUID userId,
            UUID shopId
    );

    boolean existsByUserIdAndShopId(
            UUID userId,
            UUID shopId
    );

    void deleteByUserIdAndShopId(
            UUID userId,
            UUID shopId
    );
}
