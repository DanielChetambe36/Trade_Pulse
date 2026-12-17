package org.tradepulse.order_service;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryReservationRequest {

    private UUID orderId;

    private String orderNumber;

    private UUID customerId;

    private List<InventoryReservationItem> items;

}
