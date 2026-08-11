package org.tradepulse.promotion_service;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class PromotionResponse {

    private UUID id;

    private UUID productId;

    private UUID shopId;

    private String title;

    private String description;

    private String category;

    private String status;

    private BigDecimal discountPercentage;

    private BigDecimal discountAmount;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private Boolean featured;

    private Boolean active;

    private String bannerImage;

    private String couponCode;

    private Integer usageLimit;

    private Integer usageCount;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
