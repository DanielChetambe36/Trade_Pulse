package org.tradepulse.payment_service;

import org.springframework.stereotype.Component;
import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.Payment;

import java.util.UUID;

@Component
public class ManualPaymentGateway implements PaymentGateway {

    @Override
    public boolean supports(String provider) {
        return "MANUAL".equals(provider);
    }

    @Override
    public PaymentGatewayResult process(
            Payment payment,
            ProcessPaymentRequest request) {

        return new PaymentGatewayResult(
                true,
                UUID.randomUUID().toString(),
                UUID.randomUUID().toString(),
                null,
                null
        );
    }

    @Override
    public PaymentGatewayResult refund(
            Payment payment) {

        return new PaymentGatewayResult(
                true,
                UUID.randomUUID().toString(),
                null,
                null,
                null
        );
    }
}
