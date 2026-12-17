package org.tradepulse.courier_service;

public class ReturnRequestNotFoundException extends RuntimeException {

    public ReturnRequestNotFoundException(String message) {
        super(message);
    }

}