package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.shipment.ShipmentResponse;
import org.tradepulse.courier_service.service.ShipmentService;

@RestController
@RequestMapping("/couriers/shipments")
@RequiredArgsConstructor
public class ShipmentTrackingController {

    private final ShipmentService shipmentService;

    @GetMapping("/track/{trackingNumber}")
    public ResponseEntity<ShipmentResponse> trackShipment(
            @PathVariable String trackingNumber
    ) {

        return ResponseEntity.ok(
                shipmentService.trackShipment(trackingNumber)
        );
    }

}
