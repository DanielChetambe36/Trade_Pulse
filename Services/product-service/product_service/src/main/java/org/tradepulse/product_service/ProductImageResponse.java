package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ProductImageResponse {

    private UUID id;

    private String imageUrl;

    private boolean primaryImage;

    private Integer displayOrder;

}