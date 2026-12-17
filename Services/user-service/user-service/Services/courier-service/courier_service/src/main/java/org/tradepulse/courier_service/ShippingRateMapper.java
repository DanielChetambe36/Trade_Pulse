package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.rate.ShippingRateRequest;
import org.tradepulse.courier_service.dto.rate.ShippingRateResponse;
import org.tradepulse.courier_service.entity.ShippingRate;

@Mapper(componentModel = "spring")
public interface ShippingRateMapper {

    ShippingRateResponse toResponse(ShippingRate entity);

    ShippingRate toEntity(ShippingRateRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            ShippingRateRequest request,
            @MappingTarget ShippingRate entity
    );

}
