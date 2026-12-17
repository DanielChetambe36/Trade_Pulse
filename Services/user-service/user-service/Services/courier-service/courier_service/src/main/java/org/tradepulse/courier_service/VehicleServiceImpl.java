package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.vehicle.VehicleRequest;
import org.tradepulse.courier_service.dto.vehicle.VehicleResponse;
import org.tradepulse.courier_service.entity.Vehicle;
import org.tradepulse.courier_service.exception.DuplicateResourceException;
import org.tradepulse.courier_service.exception.VehicleNotFoundException;
import org.tradepulse.courier_service.mapper.VehicleMapper;
import org.tradepulse.courier_service.repository.VehicleRepository;
import org.tradepulse.courier_service.service.VehicleService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    @Override
    public VehicleResponse createVehicle(VehicleRequest request) {

        if (vehicleRepository.existsByRegistrationNumber(
                request.getRegistrationNumber())) {

            throw new DuplicateResourceException(
                    "Vehicle with registration number "
                            + request.getRegistrationNumber()
                            + " already exists."
            );
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);
        vehicle.setActive(true);

        vehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(vehicle);
    }

    @Override
    public VehicleResponse updateVehicle(
            UUID id,
            VehicleRequest request
    ) {

        Vehicle vehicle = findVehicle(id);

        vehicleMapper.updateEntity(request, vehicle);

        vehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(vehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicle(UUID id) {

        return vehicleMapper.toResponse(findVehicle(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VehicleResponse> getVehicles(
            Pageable pageable
    ) {

        return vehicleRepository.findAll(pageable)
                .map(vehicleMapper::toResponse);
    }

    @Override
    public void deleteVehicle(UUID id) {

        Vehicle vehicle = findVehicle(id);

        vehicleRepository.delete(vehicle);
    }

    private Vehicle findVehicle(UUID id) {

        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found."
                        ));
    }

}
