package org.tradepulse.inventory_service;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class StockReservedEvent {

    public static final String TYPE =
            "STOCK_RESERVED";

    private UUID eventId;

    private String eventType;

    private Instant occurredAt;

    private UUID reservationId;

    private UUID supplierId;

    private UUID productId;

    private UUID orderId;

    private String orderNumber;

    private Integer quantity;
}
