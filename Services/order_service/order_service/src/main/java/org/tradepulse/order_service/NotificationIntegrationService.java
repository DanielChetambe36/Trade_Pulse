package org.tradepulse.order_service;

import java.util.UUID;

public interface NotificationIntegrationService {

    void sendOrderCreated(
            UUID orderId
    );

    void sendOrderCancelled(
            UUID orderId
    );

    void sendOrderDelivered(
            UUID orderId
    );

}
