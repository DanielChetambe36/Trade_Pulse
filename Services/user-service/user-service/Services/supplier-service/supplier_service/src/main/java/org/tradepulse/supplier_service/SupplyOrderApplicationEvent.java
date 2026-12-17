package org.tradepulse.supplier_service;

import lombok.Getter;
import org.tradepulse.supplier_service.SupplyOrder;

@Getter
public class SupplyOrderApplicationEvent {

    private final SupplyOrder order;

    private final SupplyOrderEventType type;


    public SupplyOrderApplicationEvent(
            SupplyOrder order,
            SupplyOrderEventType type
    ) {

        this.order = order;

        this.type = type;
    }


    public enum SupplyOrderEventType {

        CREATED,

        CONFIRMED,

        REJECTED,

        SHIPPED,

        DELIVERED,

        CANCELLED
    }
}
