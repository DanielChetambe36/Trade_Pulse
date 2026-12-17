package org.tradepulse.inventory_service;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class StockReservationFailedEvent {

    public static final String TYPE =
            "STOCK_RESERVATION_FAILED";

    private UUID eventId;

    private String eventType;

    private Instant occurredAt;

    private UUID supplierId;

    private UUID productId;

    private UUID orderId;

    private String orderNumber;

    private Integer requestedQuantity;

    private String reason;
}