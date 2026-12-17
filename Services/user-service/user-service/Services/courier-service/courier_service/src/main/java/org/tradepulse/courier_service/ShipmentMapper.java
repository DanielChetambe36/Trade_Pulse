package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.shipment.ShipmentRequest;
import org.tradepulse.courier_service.dto.shipment.ShipmentResponse;
import org.tradepulse.courier_service.entity.Shipment;

@Mapper(componentModel = "spring")
public interface ShipmentMapper {

    ShipmentResponse toResponse(Shipment shipment);

    Shipment toEntity(ShipmentRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            ShipmentRequest request,
            @MappingTarget Shipment shipment
    );

}
