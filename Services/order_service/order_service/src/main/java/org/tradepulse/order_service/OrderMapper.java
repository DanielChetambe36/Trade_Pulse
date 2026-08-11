package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.OrderResponse;
import org.tradepulse.order_service.Order;
import org.tradepulse.order_service.MapperConfiguration;

import java.util.List;

@Mapper(
        config = MapperConfiguration.class,
        uses = OrderItemMapper.class
)
public interface OrderMapper {

    OrderResponse toResponse(Order order);

    List<OrderResponse> toResponseList(List<Order> orders);

}