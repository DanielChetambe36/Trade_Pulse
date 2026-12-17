package org.tradepulse.payment_service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record RefundRequest(

        @NotNull(message = "Payment ID is required")
        UUID paymentId,

        @NotBlank(message = "Refund reason is required")
        @Size(max = 1000)
        String reason

) {
}
