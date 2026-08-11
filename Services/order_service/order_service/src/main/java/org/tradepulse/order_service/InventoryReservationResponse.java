package org.tradepulse.order_service;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReservationResponse {

    private UUID reservationId;

    private boolean reserved;

    private String message;

}
