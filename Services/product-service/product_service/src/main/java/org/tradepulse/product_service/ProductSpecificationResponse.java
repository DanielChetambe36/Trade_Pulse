package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ProductSpecificationResponse {

    private UUID id;

    private String key;

    private String value;

}
