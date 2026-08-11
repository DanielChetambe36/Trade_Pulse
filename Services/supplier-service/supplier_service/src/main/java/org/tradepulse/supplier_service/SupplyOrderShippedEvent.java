package org.tradepulse.supplier_service;

import java.util.UUID;

public class SupplyOrderShippedEvent
        extends SupplyOrderEvent {

    public static final String TYPE =
            "SUPPLY_ORDER_SHIPPED";

    public SupplyOrderShippedEvent(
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
