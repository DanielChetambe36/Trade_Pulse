package org.tradepulse.product_details_service;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VariantResponse {

    private UUID id;

    private String name;

    private String color;

    private String size;

    private String sku;

    private BigDecimal price;
}
