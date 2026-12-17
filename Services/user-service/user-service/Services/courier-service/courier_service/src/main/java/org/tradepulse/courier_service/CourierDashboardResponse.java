package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourierDashboardResponse {

    private Integer totalDeliveries;

    private Integer activeDeliveries;

    private Integer completedDeliveries;

    private Integer cancelledDeliveries;

    private Double averageRating;

    private Double earningsToday;

    private Double earningsThisMonth;

}
