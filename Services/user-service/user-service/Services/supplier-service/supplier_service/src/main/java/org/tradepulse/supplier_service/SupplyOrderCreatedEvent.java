package org.tradepulse.supplier_service;

import java.util.UUID;

public class SupplyOrderCreatedEvent
        extends SupplyOrderEvent {

    public static final String TYPE =
            "SUPPLY_ORDER_CREATED";

    public SupplyOrderCreatedEvent(
            UUID orderId,
            String orderNumber,
            UUID supplierId,
            UUID shopId,
            UUID productId,
            Integer quantity
    ) {

        super(
                TYPE,
                orderId,
                orderNumber,
                supplierId,
                shopId,
                productId,
                quantity
        );
    }
}
