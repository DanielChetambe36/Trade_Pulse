package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.courier.CourierResponse;
import org.tradepulse.courier_service.service.CourierService;

@RestController
@RequestMapping("/couriers/discovery")
@RequiredArgsConstructor
public class CourierDiscoveryController {

    private final CourierService courierService;

    @GetMapping
    public ResponseEntity<Page<CourierResponse>> discover(
            Pageable pageable) {

        return ResponseEntity.ok(
                courierService.getCouriers(pageable));
    }

}