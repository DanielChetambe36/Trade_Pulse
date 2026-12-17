package org.tradepulse.order_service;

import org.tradepulse.order_service.TimelineResponse;
import org.tradepulse.order_service.TrackingResponse;

import java.util.UUID;

public interface TrackingService {

    TrackingResponse getTracking(
            UUID orderId
    );

    TrackingResponse getLiveTracking(
            UUID orderId
    );

    TimelineResponse getTimeline(
            UUID orderId
    );

}
