package org.tradepulse.product_service;

public class BrandNotFoundException extends RuntimeException {

    public BrandNotFoundException() {
        super("Brand not found.");
    }
}
