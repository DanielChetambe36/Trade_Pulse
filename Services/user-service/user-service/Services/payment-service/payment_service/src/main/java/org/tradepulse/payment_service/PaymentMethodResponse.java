package org.tradepulse.payment_service;

import org.tradepulse.payment_service.PaymentMethod;

public record PaymentMethodResponse(

        PaymentMethod method,

        String displayName,

        boolean enabled
) {
}
