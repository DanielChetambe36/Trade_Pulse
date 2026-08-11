package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import org.tradepulse.notification_service.TradePulseEvent;
import org.tradepulse.notification_service.NotificationEventProcessor;

@Component
@RequiredArgsConstructor
@Slf4j
public class PromotionEventListener {

    private final NotificationEventProcessor eventProcessor;


    @KafkaListener(
            topics = "tradepulse.promotions.events",
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(
            TradePulseEvent event
    ) {

        log.debug(
                "Received promotion event: {}",
                event.getEventType()
        );

        eventProcessor.process(event);
    }
}
