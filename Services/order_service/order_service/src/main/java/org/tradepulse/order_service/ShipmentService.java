package org.tradepulse.order_service;

import org.tradepulse.order_service.ShipmentResponse;

import java.util.List;
import java.util.UUID;

public interface ShipmentService {

    List<ShipmentResponse> getShipments(
            UUID orderId
    );

    ShipmentResponse getShipment(
            UUID orderId,
            UUID shipmentId
    );

    void assignCourier(
            UUID orderId,
            UUID courierId
    );

}