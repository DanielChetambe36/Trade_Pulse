package org.tradepulse.promotion_service;

import org.tradepulse.promotion_service.PromotionRequest;
import org.tradepulse.promotion_service.PromotionResponse;
import org.tradepulse.promotion_service.PromotionSummaryResponse;

import java.util.List;
import java.util.UUID;

public interface PromotionService {

    /*
     * ==========================================================
     * CRUD
     * ==========================================================
     */

    List<PromotionSummaryResponse> getPromotions();

    PromotionResponse getPromotion(UUID promotionId);

    PromotionResponse createPromotion(PromotionRequest request);

    PromotionResponse updatePromotion(
            UUID promotionId,
            PromotionRequest request
    );

    void deletePromotion(UUID promotionId);

    /*
     * ==========================================================
     * Discovery
     * ==========================================================
     */

    List<PromotionSummaryResponse> getActivePromotions();

    List<PromotionSummaryResponse> getFeaturedPromotions();

    List<PromotionSummaryResponse> getPromotionsByProduct(UUID productId);

    List<PromotionSummaryResponse> getPromotionsByShop(UUID shopId);

    /*
     * ==========================================================
     * Status
     * ==========================================================
     */

    PromotionResponse activatePromotion(UUID promotionId);

    PromotionResponse deactivatePromotion(UUID promotionId);

    /*
     * ==========================================================
     * Search
     * ==========================================================
     */

    List<PromotionSummaryResponse> searchPromotions(String keyword);

    List<PromotionSummaryResponse> getPromotionsByCategory(String category);

    List<PromotionSummaryResponse> getExpiringPromotions();
}
