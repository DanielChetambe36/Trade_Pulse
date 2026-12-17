package org.tradepulse.product_service;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ProductFilterRequest {

    private UUID categoryId;

    private UUID brandId;

    private BigDecimal minPrice;

    private BigDecimal maxPrice;

    private String keyword;

    private String status;

    private Boolean featured;

    private Boolean recommended;

    private Boolean trending;

}
