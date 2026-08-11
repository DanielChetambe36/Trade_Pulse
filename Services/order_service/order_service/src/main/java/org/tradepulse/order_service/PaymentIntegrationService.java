package org.tradepulse.order_service;

import java.math.BigDecimal;
import java.util.UUID;

public interface PaymentIntegrationService {

    UUID initiatePayment(
            UUID orderId,
            BigDecimal amount
    );

    void cancelPayment(
            UUID paymentId
    );

}
