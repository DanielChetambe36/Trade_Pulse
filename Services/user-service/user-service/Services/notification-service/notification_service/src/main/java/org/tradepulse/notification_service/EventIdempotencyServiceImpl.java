package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.ProcessedEvent;
import org.tradepulse.notification_service.TradePulseEvent;
import org.tradepulse.notification_service.ProcessedEventRepository;
import org.tradepulse.notification_service.EventIdempotencyService;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class EventIdempotencyServiceImpl
        implements EventIdempotencyService {

    private final ProcessedEventRepository repository;


    @Override
    @Transactional(readOnly = true)
    public boolean alreadyProcessed(
            TradePulseEvent event
    ) {

        if (event == null || event.getEventId() == null) {
            return false;
        }

        return repository.existsByEventId(
                event.getEventId()
        );
    }


    @Override
    @Transactional
    public void markProcessed(
            TradePulseEvent event
    ) {

        if (event == null ||
                event.getEventId() == null) {

            return;
        }

        if (repository.existsByEventId(
                event.getEventId()
        )) {
            return;
        }

        ProcessedEvent processedEvent =
                ProcessedEvent.builder()
                        .eventId(event.getEventId())
                        .eventType(event.getEventType())
                        .source(event.getSource())
                        .processedAt(Instant.now())
                        .build();

        repository.save(processedEvent);
    }
}
