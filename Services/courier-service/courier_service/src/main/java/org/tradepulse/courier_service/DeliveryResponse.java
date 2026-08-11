package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class DeliveryResponse {

    private UUID id;

    private UUID shipmentId;

    private UUID driverId;

    private String trackingNumber;

    private String status;

    private String notes;

}
