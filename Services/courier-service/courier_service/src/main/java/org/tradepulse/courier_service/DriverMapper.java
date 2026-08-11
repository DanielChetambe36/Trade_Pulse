package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.driver.DriverRequest;
import org.tradepulse.courier_service.dto.driver.DriverResponse;
import org.tradepulse.courier_service.entity.Driver;

@Mapper(componentModel = "spring")
public interface DriverMapper {

    DriverResponse toResponse(Driver driver);

    Driver toEntity(DriverRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            DriverRequest request,
            @MappingTarget Driver driver
    );

}
