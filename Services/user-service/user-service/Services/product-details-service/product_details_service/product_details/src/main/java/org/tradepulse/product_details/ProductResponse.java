package org.tradepulse.product_details;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private UUID id;

    private String name;

    private String description;

    private String brand;

    private String category;

    private String sku;

    private String imageUrl;

    private BigDecimal price;

    private Boolean active;
}
