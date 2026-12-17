package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductRatingResponse {

    private Double averageRating;

    private Integer totalReviews;

}
