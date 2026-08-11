package org.tradePulse.cartService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ValidateCouponResponse {

    private boolean valid;

    private String message;

    private String couponCode;

    /**
     * PERCENTAGE or FIXED
     */
    private DiscountType discountType;

    private BigDecimal discountValue;

}
