package org.tradepulse.promotion_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.promotion_service.Promotion;
import org.tradepulse.promotion_service.PromotionCategory;
import org.tradepulse.promotion_service.PromotionStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, UUID> {

    /*
     * ==========================================================
     * Promotion Status
     * ==========================================================
     */

    List<Promotion> findByStatus(PromotionStatus status);

    List<Promotion> findByActiveTrue();

    List<Promotion> findByFeaturedTrue();

    /*
     * ==========================================================
     * Product & Shop
     * ==========================================================
     */

    List<Promotion> findByProductId(UUID productId);

    List<Promotion> findByShopId(UUID shopId);

    /*
     * ==========================================================
     * Category
     * ==========================================================
     */

    List<Promotion> findByCategory(PromotionCategory category);

    /*
     * ==========================================================
     * Search
     * ==========================================================
     */

    List<Promotion> findByTitleContainingIgnoreCase(String keyword);

    /*
     * ==========================================================
     * Expiring Promotions
     * ==========================================================
     */

    List<Promotion> findByEndDateBetween(
            LocalDateTime start,
            LocalDateTime end
    );

}
