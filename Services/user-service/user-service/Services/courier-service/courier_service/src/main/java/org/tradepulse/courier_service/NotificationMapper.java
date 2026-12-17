package org.tradepulse.courier_service;

import org.mapstruct.Mapper;
import org.tradepulse.courier_service.dto.notification.NotificationResponse;
import org.tradepulse.courier_service.entity.CourierNotification;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    NotificationResponse toResponse(CourierNotification entity);

}
