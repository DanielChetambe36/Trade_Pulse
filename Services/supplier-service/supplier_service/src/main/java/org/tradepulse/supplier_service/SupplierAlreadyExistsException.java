package org.tradepulse.supplier_service;

public class SupplierAlreadyExistsException
        extends RuntimeException {

    public SupplierAlreadyExistsException(String message) {
        super(message);
    }
}