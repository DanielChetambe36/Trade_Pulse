package org.tradepulse.courier_service;

import org.mapstruct.Mapper;
import org.tradepulse.courier_service.dto.delivery.DeliveryResponse;
import org.tradepulse.courier_service.entity.Delivery;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {

    DeliveryResponse toResponse(Delivery delivery);

}
