package org.tradepulse.inventory_service;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class StockConsumedEvent {

    public static final String TYPE =
            "STOCK_CONSUMED";

    private UUID eventId;

    private String eventType;

    private Instant occurredAt;

    private UUID reservationId;

    private UUID supplierId;

    private UUID productId;

    private UUID orderId;

    private Integer quantity;
}