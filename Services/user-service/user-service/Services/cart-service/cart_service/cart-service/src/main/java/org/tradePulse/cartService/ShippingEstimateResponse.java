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
public class ShippingEstimateResponse {

    private BigDecimal shippingCost;

    private Integer estimatedDays;

    private String courierName;

    private String serviceType;

}
