package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class ShippingRateResponse {

    private UUID id;

    private String name;

    private String region;

    private BigDecimal basePrice;

    private BigDecimal pricePerKm;

    private BigDecimal pricePerKg;

    private Boolean active;

}
