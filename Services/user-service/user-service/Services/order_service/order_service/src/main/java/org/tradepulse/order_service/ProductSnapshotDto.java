package org.tradepulse.order_service;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductSnapshotDto {

    private UUID id;

    private UUID shopId;

    private String sku;

    private String name;

    private String imageUrl;

    private BigDecimal price;

    private BigDecimal taxRate;

    private Boolean active;

}