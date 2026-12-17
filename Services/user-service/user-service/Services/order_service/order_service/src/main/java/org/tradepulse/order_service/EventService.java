package org.tradepulse.order_service;

import org.tradepulse.order_service.EventResponse;

import java.util.List;
import java.util.UUID;

public interface EventService {

    List<EventResponse> getEvents(
            UUID orderId
    );

    void publishEvent(
            UUID orderId,
            OrderEventType eventType,
            String description
    );

}
