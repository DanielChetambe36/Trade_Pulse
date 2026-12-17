package org.tradepulse.inventory_service;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class StockReleasedEvent {

    public static final String TYPE =
            "STOCK_RELEASED";

    private UUID eventId;

    private String eventType;

    private Instant occurredAt;

    private UUID reservationId;

    private UUID supplierId;

    private UUID productId;

    private UUID orderId;

    private Integer quantity;
}