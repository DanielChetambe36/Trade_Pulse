package org.tradepulse.product_details;

public class ProductDetailException extends RuntimeException {

    public ProductDetailException(String message) {
        super(message);
    }

    public ProductDetailException(String message, Throwable cause) {
        super(message, cause);
    }
}
