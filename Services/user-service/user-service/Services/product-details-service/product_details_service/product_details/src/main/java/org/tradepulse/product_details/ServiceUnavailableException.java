package org.tradepulse.product_details;

public class ServiceUnavailableException extends ProductDetailException {

    public ServiceUnavailableException(String message) {
        super(message);
    }

    public ServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
