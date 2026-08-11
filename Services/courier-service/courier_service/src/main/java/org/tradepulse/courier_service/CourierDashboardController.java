package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.courier.CourierDashboardResponse;
import org.tradepulse.courier_service.service.CourierService;

@RestController
@RequestMapping("/couriers/dashboard")
@RequiredArgsConstructor
public class CourierDashboardController {

    private final CourierService courierService;

    @GetMapping
    public ResponseEntity<CourierDashboardResponse> dashboard() {

        return ResponseEntity.ok(
                courierService.getDashboard()
        );
    }

}
