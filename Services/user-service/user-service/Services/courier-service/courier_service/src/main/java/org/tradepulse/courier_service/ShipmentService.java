package org.tradepulse.courier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.courier_service.dto.shipment.*;

import java.util.UUID;

public interface ShipmentService {

    ShipmentResponse createShipment(ShipmentRequest request);

    ShipmentResponse getShipment(UUID shipmentId);

    ShipmentResponse trackShipment(String trackingNumber);

    ShipmentResponse cancelShipment(UUID shipmentId);

    ShippingCostResponse calculateShipping(
            ShippingCalculationRequest request
    );

    DeliveryEstimateResponse estimateDelivery(
            ShippingEstimateRequest request
    );

    Page<ShipmentResponse> getShipmentHistory(Pageable pageable);

}
