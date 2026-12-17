package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ShippingCostResponse {

    private BigDecimal basePrice;

    private BigDecimal distanceCharge;

    private BigDecimal weightCharge;

    private BigDecimal totalCost;

}
