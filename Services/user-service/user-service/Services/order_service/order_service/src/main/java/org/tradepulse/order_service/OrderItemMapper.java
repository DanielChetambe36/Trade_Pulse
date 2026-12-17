package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.OrderItemResponse;
import org.tradepulse.order_service.OrderItem;
import org.tradepulse.order_service.MapperConfiguration;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface OrderItemMapper {

    OrderItemResponse toResponse(OrderItem orderItem);

    List<OrderItemResponse> toResponseList(List<OrderItem> orderItems);

}
