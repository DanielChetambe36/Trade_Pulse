package org.tradepulse.supplier_service;

import java.util.UUID;

public class SupplierNotFoundException
        extends RuntimeException {

    public SupplierNotFoundException(UUID supplierId) {
        super(
                "Supplier not found: " + supplierId
        );
    }

    public SupplierNotFoundException(String message) {
        super(message);
    }
}