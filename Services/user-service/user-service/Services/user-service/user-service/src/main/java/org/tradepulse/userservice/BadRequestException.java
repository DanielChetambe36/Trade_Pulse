package org.tradepulse.userservice;

public class BadRequestException extends RuntimeException {
    public BadRequestException( String message ) {
        super(message);
    }
}
