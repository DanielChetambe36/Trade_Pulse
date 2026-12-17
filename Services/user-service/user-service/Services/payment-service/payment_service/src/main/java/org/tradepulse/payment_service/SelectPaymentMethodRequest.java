package org.tradepulse.payment_service;

import jakarta.validation.constraints.NotNull;
import org.tradepulse.payment_service.PaymentMethod;

import java.util.UUID;

public record SelectPaymentMethodRequest(

        @NotNull(message = "Payment session ID is required")
        UUID paymentSessionId,

        @NotNull(message = "Payment method is required")
        PaymentMethod paymentMethod

) {
}
