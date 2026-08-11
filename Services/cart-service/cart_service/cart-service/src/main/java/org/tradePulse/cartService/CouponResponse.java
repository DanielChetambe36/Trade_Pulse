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
public class CouponResponse {

    private String code;

    private String discountType;

    private BigDecimal discountValue;

    private boolean active;

    private String description;

}
