package org.tradepulse.order_service;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryReservationItem {

    private UUID productId;

    private UUID shopId;

    private Integer quantity;

}
