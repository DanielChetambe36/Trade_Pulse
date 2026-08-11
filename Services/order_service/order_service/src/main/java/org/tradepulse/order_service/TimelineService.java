package org.tradepulse.order_service;

import org.tradepulse.order_service.TimelineResponse;

import java.util.UUID;

public interface TimelineService {

    TimelineResponse buildTimeline(
            UUID orderId
    );

}
