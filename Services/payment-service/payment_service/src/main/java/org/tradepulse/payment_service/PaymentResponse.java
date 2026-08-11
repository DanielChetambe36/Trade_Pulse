package org.tradepulse.payment_service;

import org.tradepulse.payment_service.PaymentMethod;
import org.tradepulse.payment_service.PaymentProvider;
import org.tradepulse.payment_service.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentResponse(

        UUID id,

        String paymentReference,

        UUID orderId,

        UUID checkoutSessionId,

        BigDecimal amount,

        String currency,

        PaymentMethod paymentMethod,

        PaymentProvider provider,

        PaymentStatus status,

        String transactionReference,

        LocalDateTime paidAt,

        LocalDateTime createdAt
) {
}
