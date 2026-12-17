package org.tradepulse.product_details;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SellerResponse {

    private UUID sellerId;

    private String sellerName;

    private BigDecimal price;

    private Double rating;

    private Integer stock;

    private Boolean verified;
}
