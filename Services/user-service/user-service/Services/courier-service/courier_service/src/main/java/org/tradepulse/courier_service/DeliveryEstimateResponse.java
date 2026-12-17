package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliveryEstimateResponse {

    private Integer estimatedHours;

    private Integer estimatedMinutes;

    private String estimatedArrival;

}
