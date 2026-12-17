package org.tradepulse.payment_service;

import org.tradepulse.payment_service.PaymentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentVerificationResponse(

        UUID paymentId,

        String paymentReference,

        PaymentStatus status,

        boolean verified,

        LocalDateTime verifiedAt
) {
}
