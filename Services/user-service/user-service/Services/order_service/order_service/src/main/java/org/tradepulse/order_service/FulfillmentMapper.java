package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.FulfillmentGroupResponse;
import org.tradepulse.order_service.FulfillmentGroup;
import org.tradepulse.order_service.MapperConfiguration;

@Mapper(config = MapperConfiguration.class)
public interface FulfillmentMapper {

    FulfillmentGroupResponse toResponse(
            FulfillmentGroup group
    );

}
