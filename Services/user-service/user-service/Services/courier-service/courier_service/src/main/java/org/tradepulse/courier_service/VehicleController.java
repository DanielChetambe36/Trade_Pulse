package org.tradepulse.courier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.vehicle.VehicleRequest;
import org.tradepulse.courier_service.dto.vehicle.VehicleResponse;
import org.tradepulse.courier_service.service.VehicleService;

import java.util.UUID;

@RestController
@RequestMapping("/couriers/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(
            @Valid @RequestBody VehicleRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehicleService.createVehicle(request));
    }

    @PutMapping("/{vehicleId}")
    public ResponseEntity<VehicleResponse> updateVehicle(
            @PathVariable UUID vehicleId,
            @Valid @RequestBody VehicleRequest request
    ) {

        return ResponseEntity.ok(
                vehicleService.updateVehicle(vehicleId, request)
        );
    }

    @GetMapping("/{vehicleId}")
    public ResponseEntity<VehicleResponse> getVehicle(
            @PathVariable UUID vehicleId
    ) {

        return ResponseEntity.ok(
                vehicleService.getVehicle(vehicleId)
        );
    }

    @GetMapping
    public ResponseEntity<Page<VehicleResponse>> getVehicles(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                vehicleService.getVehicles(pageable)
        );
    }

    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Void> deleteVehicle(
            @PathVariable UUID vehicleId
    ) {

        vehicleService.deleteVehicle(vehicleId);

        return ResponseEntity.noContent().build();
    }

}
