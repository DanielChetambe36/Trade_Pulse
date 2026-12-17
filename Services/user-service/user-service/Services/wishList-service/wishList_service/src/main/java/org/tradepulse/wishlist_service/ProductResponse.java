package org.tradepulse.wishlist_service;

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

    private String sku;

    private String image;

    private BigDecimal price;

    private BigDecimal originalPrice;

    private Double discount;

    private Boolean inStock;

    private Integer availableQuantity;

    private UUID shopId;

    private String shopName;

    private UUID brandId;

    private String brandName;

    private Double rating;
}
