package org.tradepulse.payment_service;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.tradepulse.payment_service.PaymentMethod;

import java.util.UUID;

public record ProcessPaymentRequest(

        @NotNull(message = "Payment session ID is required")
        UUID paymentSessionId,

        @NotNull(message = "Payment method is required")
        PaymentMethod paymentMethod,

        @Size(max = 500)
        String providerToken,

        @Size(max = 30)
        String phoneNumber,

        @Size(max = 500)
        String cardToken

) {
}
