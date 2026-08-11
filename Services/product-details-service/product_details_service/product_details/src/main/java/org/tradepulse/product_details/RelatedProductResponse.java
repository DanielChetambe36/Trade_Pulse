package org.tradepulse.product_details;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RelatedProductResponse {

    private UUID id;

    private String name;

    private String imageUrl;

    private BigDecimal price;
}
