
package org.tradepulse.inventory_service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOrderEvent {

    private UUID eventId;

    private String eventType;

    private Instant timestamp;

    private UUID supplierId;

    private UUID productId;

    private UUID orderId;

    private String orderNumber;

    private Integer quantity;

    private UUID shopId;
}
