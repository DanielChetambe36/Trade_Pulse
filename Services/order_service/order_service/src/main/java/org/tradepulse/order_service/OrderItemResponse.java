package org.tradepulse.order_service;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponse {

    private UUID id;

    private UUID productId;

    private UUID shopId;

    private String productName;

    private String sku;

    private String imageUrl;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalPrice;

}
