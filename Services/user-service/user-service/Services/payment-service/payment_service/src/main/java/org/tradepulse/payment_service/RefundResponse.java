package org.tradepulse.payment_service;

import org.tradepulse.payment_service.RefundStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record RefundResponse(

        UUID refundId,

        UUID paymentId,

        BigDecimal amount,

        String reason,

        RefundStatus status,

        LocalDateTime requestedAt,

        LocalDateTime processedAt
) {
}
