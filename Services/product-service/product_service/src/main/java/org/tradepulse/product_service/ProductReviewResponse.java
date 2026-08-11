package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class ProductReviewResponse {

    private UUID id;

    private UUID customerId;

    private Integer rating;

    private String review;

    private LocalDateTime createdAt;

}
