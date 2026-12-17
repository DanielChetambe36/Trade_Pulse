package org.tradepulse.payment_service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record RefundProcessedEvent(

        UUID refundId,

        UUID paymentId,

        UUID customerId,

        BigDecimal amount,

        LocalDateTime processedAt

) {
}
