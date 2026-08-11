package org.tradepulse.promotion_service;

import org.mapstruct.*;
import org.tradepulse.promotion_service.PromotionRequest;
import org.tradepulse.promotion_service.PromotionResponse;
import org.tradepulse.promotion_service.PromotionSummaryResponse;
import org.tradepulse.promotion_service.Promotion;
import org.tradepulse.promotion_service.PromotionCategory;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PromotionMapper {

    /*
     * ==========================================================
     * Entity -> Response
     * ==========================================================
     */

    @Mapping(target = "category", expression = "java(promotion.getCategory().name())")
    @Mapping(target = "status", expression = "java(promotion.getStatus().name())")
    PromotionResponse toResponse(Promotion promotion);

    /*
     * ==========================================================
     * Entity -> Summary
     * ==========================================================
     */

    @Mapping(target = "category", expression = "java(promotion.getCategory().name())")
    @Mapping(target = "status", expression = "java(promotion.getStatus().name())")
    PromotionSummaryResponse toSummary(Promotion promotion);

    /*
     * ==========================================================
     * Request -> Entity
     * ==========================================================
     */

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "usageCount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "category", expression =
            "java(PromotionCategory.valueOf(request.getCategory().toUpperCase()))")
    Promotion toEntity(PromotionRequest request);

    /*
     * ==========================================================
     * Update Existing Entity
     * ==========================================================
     */

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "usageCount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "category", expression =
            "java(request.getCategory() == null ? promotion.getCategory() : PromotionCategory.valueOf(request.getCategory().toUpperCase()))")
    void updateEntity(
            PromotionRequest request,
            @MappingTarget Promotion promotion
    );
}
