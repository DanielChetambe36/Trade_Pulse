package org.tradepulse.product_service;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class UpdateProductRequest {

    private String name;

    private String description;

    private UUID categoryId;

    private UUID brandId;

    private BigDecimal price;

    private Integer stockQuantity;

    private BigDecimal weight;

    private String unit;

}
