package org.tradepulse.payment_service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PaymentEventListener {

    @EventListener
    public void handlePaymentCompleted(
            PaymentCompletedEvent event) {

        log.info("Payment completed: {}", event.paymentReference());
    }

    @EventListener
    public void handlePaymentFailed(
            PaymentFailedEvent event) {

        log.warn("Payment failed: {}", event.reason());
    }

    @EventListener
    public void handleRefundProcessed(
            RefundProcessedEvent event) {

        log.info("Refund processed: {}", event.refundId());
    }
}
