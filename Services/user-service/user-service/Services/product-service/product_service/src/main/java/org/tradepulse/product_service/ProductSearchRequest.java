package org.tradepulse.product_service;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductSearchRequest {

    @NotBlank
    private String keyword;

}
