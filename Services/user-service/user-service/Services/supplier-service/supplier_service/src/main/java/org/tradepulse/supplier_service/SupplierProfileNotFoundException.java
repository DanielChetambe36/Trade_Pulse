package org.tradepulse.supplier_service;

import java.util.UUID;

public class SupplierProfileNotFoundException
        extends RuntimeException {

    public SupplierProfileNotFoundException(UUID userId) {
        super(
                "Supplier profile not found for user: " + userId
        );
    }
}
