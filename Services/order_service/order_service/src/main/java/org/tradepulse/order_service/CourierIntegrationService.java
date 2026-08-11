package org.tradepulse.order_service;

import java.util.UUID;

public interface CourierIntegrationService {

    UUID assignCourier(
            UUID orderId
    );

    void notifyCourier(
            UUID courierId,
            UUID orderId
    );

}
