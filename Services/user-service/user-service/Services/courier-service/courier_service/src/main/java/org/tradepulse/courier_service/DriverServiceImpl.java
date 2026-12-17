package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.driver.DriverRequest;
import org.tradepulse.courier_service.dto.driver.DriverResponse;
import org.tradepulse.courier_service.entity.Driver;
import org.tradepulse.courier_service.exception.DriverNotFoundException;
import org.tradepulse.courier_service.exception.DuplicateResourceException;
import org.tradepulse.courier_service.mapper.DriverMapper;
import org.tradepulse.courier_service.repository.DriverRepository;
import org.tradepulse.courier_service.service.DriverService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final DriverMapper driverMapper;

    @Override
    public DriverResponse createDriver(DriverRequest request) {

        driverRepository.findByEmail(request.getEmail())
                .ifPresent(driver -> {
                    throw new DuplicateResourceException(
                            "Driver with email already exists."
                    );
                });
        if (request.getDrivingLicense() == null ||
                request.getDrivingLicense().isBlank()) {

            throw new BadRequestException(
                    "Driving licence is required."
            );
        }

        Optional<Driver> existing =
                driverRepository.findByDrivingLicense(
                        request.getDrivingLicense());

        if (existing.isPresent()
                && !existing.get().getId().equals(id)) {

            throw new DuplicateResourceException(
                    "Driving licence already exists."
            );
        }

        Driver driver = driverMapper.toEntity(request);

        driver.setActive(true);

        driver = driverRepository.save(driver);

        return driverMapper.toResponse(driver);
    }

    @Override
    public DriverResponse updateDriver(
            UUID id,
            DriverRequest request
    ) {

        Driver driver = findDriver(id);

        driverRepository.findByEmail(request.getEmail())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new DuplicateResourceException(
                                "Driver email already exists."
                        );
                    }
                });

        driverMapper.updateEntity(request, driver);

        driver = driverRepository.save(driver);

        return driverMapper.toResponse(driver);
    }

    @Override
    @Transactional(readOnly = true)
    public DriverResponse getDriver(UUID id) {

        return driverMapper.toResponse(
                findDriver(id)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DriverResponse> getDrivers(
            Pageable pageable
    ) {

        return driverRepository.findAll(pageable)
                .map(driverMapper::toResponse);
    }

    @Override
    public void deleteDriver(UUID id) {

        Driver driver = findDriver(id);

        driverRepository.delete(driver);
    }

    private Driver findDriver(UUID id) {

        return driverRepository.findById(id)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "Driver not found."
                        ));
    }

}
