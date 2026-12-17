package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/orders/{orderId}")
@RequiredArgsConstructor
public class TrackingController {

    private final TrackingService trackingService;

    @GetMapping("/tracking")
    public TrackingResponse tracking(
            @PathVariable UUID orderId
    ) {
        return trackingService.getTracking(orderId);
    }

    @GetMapping("/tracking/live")
    public TrackingResponse liveTracking(
            @PathVariable UUID orderId
    ) {
        return trackingService.getLiveTracking(orderId);
    }

    @GetMapping("/timeline")
    public TimelineResponse timeline(
            @PathVariable UUID orderId
    ) {
        return trackingService.getTimeline(orderId);
    }

}
