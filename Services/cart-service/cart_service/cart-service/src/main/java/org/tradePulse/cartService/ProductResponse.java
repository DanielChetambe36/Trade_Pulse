package org.tradePulse.cartService;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

    private UUID id;

    private UUID shopId;

    private UUID sellerId;

    private String name;

    private String sku;

    private String imageUrl;

    private BigDecimal price;

    private Boolean active;

}
