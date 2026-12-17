package org.tradepulse.payment_service;

import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.Payment;

public interface PaymentGateway {

    boolean supports(String provider);

    PaymentGatewayResult process(
            Payment payment,
            ProcessPaymentRequest request);

    PaymentGatewayResult refund(
            Payment payment);

}
