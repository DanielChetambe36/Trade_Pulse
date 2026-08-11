package org.tradepulse.supplier_service;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public abstract class SupplyOrderEvent {

    private final UUID eventId;

    private final String eventType;

    private final Instant occurredAt;

    private final UUID orderId;

    private final String orderNumber;

    private final UUID supplierId;

    private final UUID shopId;

    private final UUID productId;

    private final Integer quantity;

    protected SupplyOrderEvent(
            String eventType,
            UUID orderId,
            String orderNumber,
            UUID supplierId,
            UUID shopId,
            UUID productId,
            Integer quantity
    ) {

        this.eventId = UUID.randomUUID();

        this.eventType = eventType;

        this.occurredAt = Instant.now();

        this.orderId = orderId;

        this.orderNumber = orderNumber;

        this.supplierId = supplierId;

        this.shopId = shopId;

        this.productId = productId;

        this.quantity = quantity;
    }
}
