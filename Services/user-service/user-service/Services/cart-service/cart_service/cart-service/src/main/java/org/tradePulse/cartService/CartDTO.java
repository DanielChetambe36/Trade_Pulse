package org.tradePulse.cartService;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartDTO {

    private UUID id;

    private UUID userId;

    private String guestToken;

    private List<CartItemDTO> items;

    private String couponCode;

    private BigDecimal subtotal;

    private BigDecimal discount;

    private BigDecimal shippingCost;

    private BigDecimal tax;

    private BigDecimal total;

    private Integer totalItems;

    private Boolean checkedOut;

    private Boolean active;

}
