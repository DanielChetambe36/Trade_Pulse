package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradepulse.order_service.TimelineEventResponse;
import org.tradepulse.order_service.TimelineResponse;
import org.tradepulse.order_service.OrderEvent;
import org.tradepulse.order_service.TimelineMapper;
import org.tradepulse.order_service.EventRepository;
import org.tradepulse.order_service.TimelineService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TimelineServiceImpl
        implements TimelineService {

    private final EventRepository eventRepository;

    private final TimelineMapper timelineMapper;

    @Override
    public TimelineResponse buildTimeline(
            UUID orderId
    ) {

        List<OrderEvent> events =
                eventRepository.findByOrderIdOrderByOccurredAtAsc(orderId);

        List<TimelineEventResponse> responses =
                timelineMapper.toResponseList(events);

        return TimelineResponse.builder()
                .events(responses)
                .build();

    }

}
