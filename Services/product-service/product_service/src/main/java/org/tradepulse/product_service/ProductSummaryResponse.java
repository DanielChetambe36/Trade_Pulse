package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class ProductSummaryResponse {

    private UUID id;

    private String name;

    private String sku;

    private BigDecimal price;

    private Integer stockQuantity;

    private Double averageRating;

    private String primaryImage;

    private String category;

    private String brand;

    private String status;

}
