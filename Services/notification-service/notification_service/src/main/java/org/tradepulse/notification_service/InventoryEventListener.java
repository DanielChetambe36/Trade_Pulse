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
public class InventoryEventListener {

    private final NotificationEventProcessor eventProcessor;


    @KafkaListener(
            topics = "tradepulse.inventory.events",
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(
            TradePulseEvent event
    ) {

        log.debug(
                "Received inventory event: {}",
                event.getEventType()
        );

        eventProcessor.process(event);
    }
}
