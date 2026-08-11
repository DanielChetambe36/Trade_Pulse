package org.tradepulse.order_service;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.tradepulse.order_service.InventoryReservationRequest;
import org.tradepulse.order_service.InventoryReservationResponse;

import java.util.UUID;

@HttpExchange("/internal/inventory")
public interface InventoryClient {

    @PostExchange("/reserve")
    InventoryReservationResponse reserveInventory(
            @RequestBody InventoryReservationRequest request
    );

    @PostExchange("/release")
    void releaseInventory(
            @RequestBody UUID reservationId
    );

}
