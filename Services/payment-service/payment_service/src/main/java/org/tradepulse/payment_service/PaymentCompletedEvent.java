package org.tradepulse.payment_service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentCompletedEvent(

        UUID paymentId,

        UUID orderId,

        UUID customerId,

        BigDecimal amount,

        String currency,

        String paymentReference,

        String transactionReference,

        LocalDateTime paidAt

) {
}