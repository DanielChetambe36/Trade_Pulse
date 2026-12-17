package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentEventPublisherImpl
        implements PaymentEventPublisher {

    private final ApplicationEventPublisher publisher;

    @Override
    public void publishPaymentCompleted(
            PaymentCompletedEvent event) {

        publisher.publishEvent(event);
    }

    @Override
    public void publishPaymentFailed(
            PaymentFailedEvent event) {

        publisher.publishEvent(event);
    }

    @Override
    public void publishRefundProcessed(
            RefundProcessedEvent event) {

        publisher.publishEvent(event);
    }
}
