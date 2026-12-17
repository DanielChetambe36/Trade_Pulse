package org.tradepulse.promotion_service;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class PromotionRequest {

    @NotNull(message = "Product ID is required")
    private UUID productId;

    @NotNull(message = "Shop ID is required")
    private UUID shopId;

    @NotBlank(message = "Promotion title is required")
    private String title;

    private String description;

    @NotBlank(message = "Promotion category is required")
    private String category;

    private BigDecimal discountPercentage;

    private BigDecimal discountAmount;

    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDateTime startDate;

    @NotNull(message = "End date is required")
    @Future(message = "End date must be in the future")
    private LocalDateTime endDate;

    private Boolean featured;

    private String bannerImage;

    private String couponCode;

    private Integer usageLimit;
}
