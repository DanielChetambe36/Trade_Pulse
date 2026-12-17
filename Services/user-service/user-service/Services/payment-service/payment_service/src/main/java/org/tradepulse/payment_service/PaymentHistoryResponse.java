package org.tradepulse.payment_service;

import org.tradepulse.payment_service.PaymentMethod;
import org.tradepulse.payment_service.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentHistoryResponse(

        UUID paymentId,

        String paymentReference,

        BigDecimal amount,

        String currency,

        PaymentMethod paymentMethod,

        PaymentStatus status,

        LocalDateTime paidAt
) {
}
