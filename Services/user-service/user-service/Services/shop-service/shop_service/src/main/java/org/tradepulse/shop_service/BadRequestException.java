package org.tradepulse.shop_service;

public class BadRequestException
        extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }

}
