package org.tradepulse.courier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.shipment.ShipmentRequest;
import org.tradepulse.courier_service.dto.shipment.ShipmentResponse;
import org.tradepulse.courier_service.service.ShipmentService;

import java.util.UUID;

@RestController
@RequestMapping("/couriers/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @PostMapping
    public ResponseEntity<ShipmentResponse> createShipment(
            @Valid @RequestBody ShipmentRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shipmentService.createShipment(request));
    }

    @GetMapping("/{shipmentId}")
    public ResponseEntity<ShipmentResponse> getShipment(
            @PathVariable UUID shipmentId
    ) {

        return ResponseEntity.ok(
                shipmentService.getShipment(shipmentId)
        );
    }

    @PatchMapping("/{shipmentId}/cancel")
    public ResponseEntity<ShipmentResponse> cancelShipment(
            @PathVariable UUID shipmentId
    ) {

        return ResponseEntity.ok(
                shipmentService.cancelShipment(shipmentId)
        );
    }

    @GetMapping("/history")
    public ResponseEntity<Page<ShipmentResponse>> shipmentHistory(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                shipmentService.getShipmentHistory(pageable)
        );
    }

}
