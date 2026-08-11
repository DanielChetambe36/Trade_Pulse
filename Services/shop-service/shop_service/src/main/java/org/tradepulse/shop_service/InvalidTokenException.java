package org.tradepulse.shop_service;

public class InvalidTokenException extends RuntimeException {

    public InvalidTokenException() {
        super("Invalid or expired token.");
    }

    public InvalidTokenException(String message) {
        super(message);
    }
}
