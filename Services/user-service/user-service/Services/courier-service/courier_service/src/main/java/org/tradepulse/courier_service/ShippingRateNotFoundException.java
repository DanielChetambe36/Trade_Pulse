package org.tradepulse.courier_service;

public class ShippingRateNotFoundException extends RuntimeException {

    public ShippingRateNotFoundException(String message) {
        super(message);
    }

}
