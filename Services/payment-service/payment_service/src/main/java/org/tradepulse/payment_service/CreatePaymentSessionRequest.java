package org.tradepulse.payment_service;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreatePaymentSessionRequest(

        @NotNull(message = "Checkout session ID is required")
        UUID checkoutSessionId

) {
}
