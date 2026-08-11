package org.tradepulse.payment_service;

import org.springframework.stereotype.Component;
import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.Payment;

import java.util.UUID;

@Component
public class StripePaymentGateway implements PaymentGateway {

    @Override
    public boolean supports(String provider) {
        return "STRIPE".equals(provider);
    }

    @Override
    public PaymentGatewayResult process(
            Payment payment,
            ProcessPaymentRequest request) {

        /*
         * Stripe SDK will be implemented here.
         */

        return new PaymentGatewayResult(
                true,
                UUID.randomUUID().toString(),
                "stripe_" + UUID.randomUUID(),
                "AUTH-" + UUID.randomUUID(),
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
