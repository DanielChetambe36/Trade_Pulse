package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.courier.CourierAnalyticsResponse;
import org.tradepulse.courier_service.service.CourierService;

@RestController
@RequestMapping("/couriers/analytics")
@RequiredArgsConstructor
public class CourierAnalyticsController {

    private final CourierService courierService;

    @GetMapping
    public ResponseEntity<CourierAnalyticsResponse> analytics() {

        return ResponseEntity.ok(
                courierService.getAnalytics()
        );
    }

}
