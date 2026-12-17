package org.tradepulse.order_service;

import java.util.UUID;

public interface InventoryIntegrationService {

    org.tradepulse.order_service.InventoryReservationResponse reserveInventory(
            org.tradepulse.order_service.InventoryReservationRequest request
    );

    void releaseInventory(
            UUID reservationId
    );

}