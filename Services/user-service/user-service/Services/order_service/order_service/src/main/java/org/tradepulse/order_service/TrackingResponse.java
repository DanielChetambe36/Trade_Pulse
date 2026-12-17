package org.tradepulse.order_service;

import lombok.*;
import org.tradepulse.order_service.DeliveryStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingResponse {

    private UUID shipmentId;

    private String trackingNumber;

    private UUID courierId;

    private DeliveryStatus status;

    private Double latitude;

    private Double longitude;

    private String currentLocation;

    private LocalDateTime lastUpdated;

    private LocalDateTime estimatedDeliveryTime;

}
