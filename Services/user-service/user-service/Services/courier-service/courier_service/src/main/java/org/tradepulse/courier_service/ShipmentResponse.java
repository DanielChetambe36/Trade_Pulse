package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShipmentResponse {

    private String trackingNumber;

    private String status;

    private Double weightKg;

    private String recipientName;

}
