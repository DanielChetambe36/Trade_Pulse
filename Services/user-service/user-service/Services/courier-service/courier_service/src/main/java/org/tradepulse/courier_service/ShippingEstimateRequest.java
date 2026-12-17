package org.tradepulse.courier_service;

import lombok.Data;

@Data
public class ShippingEstimateRequest {

    private Double distanceKm;

    private String destination;

}
