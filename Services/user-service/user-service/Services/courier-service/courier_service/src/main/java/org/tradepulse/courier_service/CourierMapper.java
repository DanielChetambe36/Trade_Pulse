package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.courier.CourierRequest;
import org.tradepulse.courier_service.dto.courier.CourierResponse;
import org.tradepulse.courier_service.entity.Courier;

@Mapper(componentModel = "spring")
public interface CourierMapper {

    CourierResponse toResponse(Courier courier);

    Courier toEntity(CourierRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            CourierRequest request,
            @MappingTarget Courier courier
    );

}
