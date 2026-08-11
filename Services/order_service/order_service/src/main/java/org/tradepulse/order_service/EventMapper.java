package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.EventResponse;
import org.tradepulse.order_service.OrderEvent;
import org.tradepulse.order_service.MapperConfiguration;

@Mapper(config = MapperConfiguration.class)
public interface EventMapper {

    EventResponse toResponse(
            OrderEvent event
    );

}