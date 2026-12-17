package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourierAnalyticsResponse {

    private Integer totalShipments;

    private Integer completedShipments;

    private Integer failedShipments;

    private Double averageDeliveryTime;

    private Double averageRating;

    private Double totalRevenue;

}
