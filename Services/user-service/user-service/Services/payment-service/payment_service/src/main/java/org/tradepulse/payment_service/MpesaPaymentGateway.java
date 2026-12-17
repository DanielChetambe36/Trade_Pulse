package org.tradepulse.payment_service;

import org.springframework.stereotype.Component;
import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.Payment;

import java.util.UUID;

@Component
public class MpesaPaymentGateway implements PaymentGateway {

    @Override
    public boolean supports(String provider) {
        return "MPESA".equals(provider);
    }

    @Override
    public PaymentGatewayResult process(
            Payment payment,
            ProcessPaymentRequest request) {

        /*
         * Daraja API implementation goes here.
         */

        return new PaymentGatewayResult(
                true,
                UUID.randomUUID().toString(),
                "mpesa_" + UUID.randomUUID(),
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
