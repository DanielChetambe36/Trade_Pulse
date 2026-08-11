package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.ShipmentResponse;
import org.tradepulse.order_service.Shipment;
import org.tradepulse.order_service.MapperConfiguration;

import java.util.List;

@Mapper(
        config = MapperConfiguration.class,
        uses = ShipmentItemMapper.class
)
public interface ShipmentMapper {

    ShipmentResponse toResponse(Shipment shipment);

    List<ShipmentResponse> toResponseList(List<Shipment> shipments);

}