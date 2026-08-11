package org.tradepulse.payment_service;

public interface PaymentEventPublisher {

    void publishPaymentCompleted(
            PaymentCompletedEvent event);

    void publishPaymentFailed(
            PaymentFailedEvent event);

    void publishRefundProcessed(
            RefundProcessedEvent event);

}
