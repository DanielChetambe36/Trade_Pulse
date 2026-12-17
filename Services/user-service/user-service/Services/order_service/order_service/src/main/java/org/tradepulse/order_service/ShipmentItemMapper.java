package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tradepulse.order_service.ShipmentItemResponse;
import org.tradepulse.order_service.ShipmentItem;
import org.tradepulse.order_service.MapperConfiguration;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface ShipmentItemMapper {

    @Mapping(target = "orderItemId", source = "orderItem.id")
    @Mapping(target = "productName", source = "orderItem.productName")
    ShipmentItemResponse toResponse(ShipmentItem shipmentItem);

    List<ShipmentItemResponse> toResponseList(List<ShipmentItem> shipmentItems);

}
