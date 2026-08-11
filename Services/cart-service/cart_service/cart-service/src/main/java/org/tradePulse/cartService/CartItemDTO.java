package org.tradePulse.cartService;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {

    private UUID id;

    private UUID productId;

    private UUID shopId;

    private UUID sellerId;

    private String productName;

    private String sku;

    private String imageUrl;

    private String variant;

    private BigDecimal unitPrice;

    private Integer quantity;

    private BigDecimal subtotal;

    private Boolean available;

}
