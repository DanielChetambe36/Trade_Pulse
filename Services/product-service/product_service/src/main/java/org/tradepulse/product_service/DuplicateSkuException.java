package org.tradepulse.product_service;

public class DuplicateSkuException extends RuntimeException {

    public DuplicateSkuException() {
        super("SKU already exists.");
    }
}
