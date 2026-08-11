package org.tradepulse.payment_service;

import java.util.UUID;

public record PaymentFailedEvent(

        UUID paymentId,

        UUID orderId,

        UUID customerId,

        String reason

) {
}
