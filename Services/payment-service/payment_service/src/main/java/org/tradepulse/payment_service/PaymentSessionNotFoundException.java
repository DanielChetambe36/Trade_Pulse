package org.tradepulse.payment_service;

public class PaymentSessionNotFoundException extends RuntimeException {

    public PaymentSessionNotFoundException(String message) {
        super(message);
    }
}
