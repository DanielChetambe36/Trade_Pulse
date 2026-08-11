package org.tradePulse.cartService;

public class UnauthorizedCartAccessException
        extends RuntimeException {

    public UnauthorizedCartAccessException() {

        super("You are not allowed to access this cart.");

    }

}

