package org.tradepulse.courier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.courier_service.dto.driver.*;

import java.util.UUID;

public interface DriverService {

    DriverResponse createDriver(DriverRequest request);

    DriverResponse updateDriver(UUID id, DriverRequest request);

    DriverResponse getDriver(UUID id);

    Page<DriverResponse> getDrivers(Pageable pageable);

    void deleteDriver(UUID id);

}
