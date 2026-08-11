package org.tradepulse.product_service;

public class DuplicateBarcodeException extends RuntimeException {

    public DuplicateBarcodeException() {
        super("Barcode already exists.");
    }
}
