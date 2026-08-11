package org.tradepulse.courier_service;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ShippingRateRequest {

    private String name;

    private String region;

    private BigDecimal basePrice;

    private BigDecimal pricePerKm;

    private BigDecimal pricePerKg;

}
