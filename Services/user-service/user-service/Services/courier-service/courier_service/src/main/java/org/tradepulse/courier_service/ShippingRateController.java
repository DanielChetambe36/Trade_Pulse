package org.tradepulse.courier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.rate.ShippingRateRequest;
import org.tradepulse.courier_service.dto.rate.ShippingRateResponse;
import org.tradepulse.courier_service.service.ShippingRateService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/couriers/shipping-rates")
@RequiredArgsConstructor
public class ShippingRateController {

    private final ShippingRateService shippingRateService;

    @PostMapping
    public ResponseEntity<ShippingRateResponse> createRate(
            @Valid @RequestBody ShippingRateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shippingRateService.createRate(request));
    }

    @PutMapping("/{rateId}")
    public ResponseEntity<ShippingRateResponse> updateRate(
            @PathVariable UUID rateId,
            @Valid @RequestBody ShippingRateRequest request) {

        return ResponseEntity.ok(
                shippingRateService.updateRate(rateId, request));
    }

    @GetMapping("/{rateId}")
    public ResponseEntity<ShippingRateResponse> getRate(
            @PathVariable UUID rateId) {

        return ResponseEntity.ok(
                shippingRateService.getRate(rateId));
    }

    @GetMapping
    public ResponseEntity<List<ShippingRateResponse>> getRates() {

        return ResponseEntity.ok(
                shippingRateService.getRates());
    }

    @DeleteMapping("/{rateId}")
    public ResponseEntity<Void> deleteRate(
            @PathVariable UUID rateId) {

        shippingRateService.deleteRate(rateId);

        return ResponseEntity.noContent().build();
    }

}

