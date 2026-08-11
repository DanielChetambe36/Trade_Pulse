package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class ProductResponse {

    private UUID id;

    private String name;

    private String description;

    private String sku;

    private String barcode;

    private String category;

    private String brand;

    private BigDecimal price;

    private Integer stockQuantity;

    private Double weight;

    private String unit;

    private Double averageRating;

    private Integer totalReviews;

    private Integer totalSales;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
