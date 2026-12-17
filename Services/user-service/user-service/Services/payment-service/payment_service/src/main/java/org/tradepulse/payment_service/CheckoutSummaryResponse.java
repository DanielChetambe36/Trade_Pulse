package org.tradepulse.payment_service;

import java.math.BigDecimal;
import java.util.UUID;

public record CheckoutSummaryResponse(

        UUID checkoutSessionId,

        UUID orderId,

        UUID customerId,

        BigDecimal totalAmount,

        String currency

) {
}
