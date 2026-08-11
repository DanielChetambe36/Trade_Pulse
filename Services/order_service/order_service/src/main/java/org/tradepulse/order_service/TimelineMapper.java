package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.TimelineEventResponse;
import org.tradepulse.order_service.OrderEvent;
import org.tradepulse.order_service.MapperConfiguration;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface TimelineMapper {

    TimelineEventResponse toResponse(OrderEvent event);

    List<TimelineEventResponse> toResponseList(List<OrderEvent> events);

}
