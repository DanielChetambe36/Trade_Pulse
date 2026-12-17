package org.tradepulse.courier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.courier_service.dto.vehicle.*;

import java.util.UUID;

public interface VehicleService {

    VehicleResponse createVehicle(VehicleRequest request);

    VehicleResponse updateVehicle(UUID id, VehicleRequest request);

    VehicleResponse getVehicle(UUID id);

    Page<VehicleResponse> getVehicles(Pageable pageable);

    void deleteVehicle(UUID id);

}
