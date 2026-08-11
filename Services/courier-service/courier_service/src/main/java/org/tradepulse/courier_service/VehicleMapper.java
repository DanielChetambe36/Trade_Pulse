package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.vehicle.VehicleRequest;
import org.tradepulse.courier_service.dto.vehicle.VehicleResponse;
import org.tradepulse.courier_service.entity.Vehicle;

@Mapper(componentModel = "spring")
public interface VehicleMapper {

    VehicleResponse toResponse(Vehicle vehicle);

    Vehicle toEntity(VehicleRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            VehicleRequest request,
            @MappingTarget Vehicle vehicle
    );

}
