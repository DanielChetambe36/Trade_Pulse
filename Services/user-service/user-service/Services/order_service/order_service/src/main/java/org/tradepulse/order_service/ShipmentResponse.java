package org.tradepulse.order_service;

import lombok.*;
import org.tradepulse.order_service.DeliveryStatus;
import org.tradepulse.order_service.ShipmentStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShipmentResponse {

    private UUID id;

    private String shipmentNumber;

    private String trackingNumber;

    private UUID courierId;

    private UUID shopId;

    private ShipmentStatus shipmentStatus;

    private DeliveryStatus deliveryStatus;

    private LocalDateTime estimatedDeliveryTime;

    private LocalDateTime deliveredAt;

    private List<ShipmentItemResponse> items;

}
