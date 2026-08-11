package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.ReviewResponse;
import org.tradepulse.order_service.OrderReview;
import org.tradepulse.order_service.MapperConfiguration;

@Mapper(config = MapperConfiguration.class)
public interface ReviewMapper {

    ReviewResponse toResponse(
            OrderReview review
    );

}
