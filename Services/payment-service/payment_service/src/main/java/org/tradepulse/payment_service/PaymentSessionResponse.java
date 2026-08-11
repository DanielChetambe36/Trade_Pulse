package org.tradepulse.payment_service;

import org.tradepulse.payment_service.PaymentMethod;
import org.tradepulse.payment_service.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentSessionResponse(

        UUID id,

        UUID checkoutSessionId,

        UUID orderId,

        BigDecimal amount,

        String currency,

        PaymentMethod selectedMethod,

        PaymentStatus status,

        LocalDateTime expiresAt,

        LocalDateTime createdAt
) {
}
