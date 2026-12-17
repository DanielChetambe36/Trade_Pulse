package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.TrackingResponse;
import org.tradepulse.order_service.Shipment;
import org.tradepulse.order_service.MapperConfiguration;

@Mapper(config = MapperConfiguration.class)
public interface TrackingMapper {

    TrackingResponse toResponse(
            Shipment shipment
    );

}
