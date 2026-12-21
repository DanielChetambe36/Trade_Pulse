package org.tradepulse.product_service;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class CreateProductRequest {

    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private String sku;

    private String barcode;

    @NotNull
    private UUID categoryId;

    @NotNull
    private UUID brandId;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal price;

    @Min(0)
    private Integer stockQuantity;

    private BigDecimal weight;

    private String unit;

}