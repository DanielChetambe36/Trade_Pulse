package org.tradepulse.courier_service;

import lombok.Data;

@Data
public class ShippingCalculationRequest {

    private Double distanceKm;

    private Double weightKg;

    private String destination;

}
