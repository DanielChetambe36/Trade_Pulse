package org.tradepulse.wishlist_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.wishlist_service.FollowedBrand;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FollowedBrandRepository extends JpaRepository<FollowedBrand, UUID> {

    List<FollowedBrand> findByUserId(UUID userId);

    Optional<FollowedBrand> findByUserIdAndBrandId(
            UUID userId,
            UUID brandId
    );

    boolean existsByUserIdAndBrandId(
            UUID userId,
            UUID brandId
    );

    void deleteByUserIdAndBrandId(
            UUID userId,
            UUID brandId
    );
}
