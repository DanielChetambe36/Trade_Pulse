package org.tradepulse.promotion_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.promotion_service.PromotionRequest;
import org.tradepulse.promotion_service.PromotionResponse;
import org.tradepulse.promotion_service.PromotionSummaryResponse;
import org.tradepulse.promotion_service.Promotion;
import org.tradepulse.promotion_service.PromotionCategory;
import org.tradepulse.promotion_service.PromotionStatus;
import org.tradepulse.promotion_service.PromotionNotFoundException;
import org.tradepulse.promotion_service.PromotionMapper;
import org.tradepulse.promotion_service.PromotionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final PromotionMapper promotionMapper;

    /*
     * ==========================================================
     * Helper Methods
     * ==========================================================
     */

    private Promotion getPromotionEntity(UUID promotionId) {
        return promotionRepository.findById(promotionId)
                .orElseThrow(() ->
                        new PromotionNotFoundException(
                                "Promotion not found with ID: " + promotionId
                        ));
    }

    /*
     * ==========================================================
     * CRUD
     * ==========================================================
     */

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getPromotions() {

        return promotionRepository.findAll()
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PromotionResponse getPromotion(UUID promotionId) {

        return promotionMapper.toResponse(
                getPromotionEntity(promotionId)
        );
    }

    @Override
    public PromotionResponse createPromotion(PromotionRequest request) {

        Promotion promotion = promotionMapper.toEntity(request);

        promotion.setStatus(PromotionStatus.DRAFT);
        promotion.setActive(false);

        Promotion saved = promotionRepository.save(promotion);

        return promotionMapper.toResponse(saved);
    }

    @Override
    public PromotionResponse updatePromotion(
            UUID promotionId,
            PromotionRequest request
    ) {

        Promotion promotion = getPromotionEntity(promotionId);

        promotionMapper.updateEntity(request, promotion);

        Promotion updated = promotionRepository.save(promotion);

        return promotionMapper.toResponse(updated);
    }

    @Override
    public void deletePromotion(UUID promotionId) {

        Promotion promotion = getPromotionEntity(promotionId);

        promotionRepository.delete(promotion);
    }

    /*
     * ==========================================================
     * Discovery
     * ==========================================================
     */

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getActivePromotions() {

        return promotionRepository.findByActiveTrue()
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getFeaturedPromotions() {

        return promotionRepository.findByFeaturedTrue()
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getPromotionsByProduct(UUID productId) {

        return promotionRepository.findByProductId(productId)
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getPromotionsByShop(UUID shopId) {

        return promotionRepository.findByShopId(shopId)
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    /*
     * ==========================================================
     * Promotion Status
     * ==========================================================
     */

    @Override
    public PromotionResponse activatePromotion(UUID promotionId) {

        Promotion promotion = getPromotionEntity(promotionId);

        promotion.setActive(true);
        promotion.setStatus(PromotionStatus.ACTIVE);

        Promotion updated = promotionRepository.save(promotion);

        return promotionMapper.toResponse(updated);
    }

    @Override
    public PromotionResponse deactivatePromotion(UUID promotionId) {

        Promotion promotion = getPromotionEntity(promotionId);

        promotion.setActive(false);
        promotion.setStatus(PromotionStatus.PAUSED);

        Promotion updated = promotionRepository.save(promotion);

        return promotionMapper.toResponse(updated);
    }

    /*
     * ==========================================================
     * Search & Filters
     * ==========================================================
     */

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> searchPromotions(String keyword) {

        return promotionRepository
                .findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getPromotionsByCategory(String category) {

        PromotionCategory promotionCategory;

        try {
            promotionCategory = PromotionCategory.valueOf(
                    category.toUpperCase()
            );
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "Invalid promotion category: " + category
            );
        }

        return promotionRepository
                .findByCategory(promotionCategory)
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionSummaryResponse> getExpiringPromotions() {

        LocalDateTime now = LocalDateTime.now();

        LocalDateTime nextSevenDays = now.plusDays(7);

        return promotionRepository
                .findByEndDateBetween(now, nextSevenDays)
                .stream()
                .map(promotionMapper::toSummary)
                .toList();
    }
}


