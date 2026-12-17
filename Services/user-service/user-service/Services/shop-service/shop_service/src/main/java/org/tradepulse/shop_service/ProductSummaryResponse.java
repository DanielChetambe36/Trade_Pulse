package org.tradepulse.shop_service;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSummaryResponse {

    private Long id;

    private String name;

    private String sku;

    private String imageUrl;

    private Double price;

    private Double rating;

    private Integer stock;

}
