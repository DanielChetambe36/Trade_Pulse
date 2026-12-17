package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.delivery.DeliveryResponse;
import org.tradepulse.courier_service.service.DeliveryService;

import java.util.UUID;

@RestController
@RequestMapping("/couriers/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PatchMapping("/{deliveryId}/accept")
    public ResponseEntity<DeliveryResponse> acceptDelivery(
            @PathVariable UUID deliveryId
    ) {

        return ResponseEntity.ok(
                deliveryService.acceptDelivery(deliveryId)
        );
    }

    @PatchMapping("/{deliveryId}/reject")
    public ResponseEntity<DeliveryResponse> rejectDelivery(
            @PathVariable UUID deliveryId
    ) {

        return ResponseEntity.ok(
                deliveryService.rejectDelivery(deliveryId)
        );
    }

    @PatchMapping("/{deliveryId}/pickup")
    public ResponseEntity<DeliveryResponse> pickup(
            @PathVariable UUID deliveryId
    ) {

        return ResponseEntity.ok(
                deliveryService.pickup(deliveryId)
        );
    }

    @PatchMapping("/{deliveryId}/transit")
    public ResponseEntity<DeliveryResponse> inTransit(
            @PathVariable UUID deliveryId
    ) {

        return ResponseEntity.ok(
                deliveryService.inTransit(deliveryId)
        );
    }

    @PatchMapping("/{deliveryId}/deliver")
    public ResponseEntity<DeliveryResponse> deliver(
            @PathVariable UUID deliveryId
    ) {

        return ResponseEntity.ok(
                deliveryService.deliver(deliveryId)
        );
    }

    @GetMapping("/assigned")
    public ResponseEntity<Page<DeliveryResponse>> assignedDeliveries(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                deliveryService.assignedDeliveries(pageable)
        );
    }

    @GetMapping("/history")
    public ResponseEntity<Page<DeliveryResponse>> deliveryHistory(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                deliveryService.deliveryHistory(pageable)
        );
    }

}
