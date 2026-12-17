package org.tradepulse.order_service;

import org.tradepulse.order_service.Order;
import org.tradepulse.order_service.OrderEvent;

public interface EventFactory {

    OrderEvent orderCreated(
            Order order
    );

    OrderEvent orderCancelled(
            Order order,
            String reason
    );

    OrderEvent orderDelivered(
            Order order
    );

}
