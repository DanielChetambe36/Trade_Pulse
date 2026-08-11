package org.tradepulse.userservice;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException( String message ) {
        super(message);
    }
}
