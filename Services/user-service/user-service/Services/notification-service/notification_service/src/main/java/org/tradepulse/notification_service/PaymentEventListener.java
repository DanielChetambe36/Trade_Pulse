package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import org.tradepulse.notificationservice.event.model.TradePulseEvent;
import org.tradepulse.notificationservice.service.NotificationEventProcessor;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentEventListener {

    private final NotificationEventProcessor eventProcessor;


    @KafkaListener(
            topics = "tradepulse.payments.events",
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(
            TradePulseEvent event
    ) {

        log.debug(
                "Received payment event: {}",
                event.getEventType()
        );

        eventProcessor.process(event);
    }
}
