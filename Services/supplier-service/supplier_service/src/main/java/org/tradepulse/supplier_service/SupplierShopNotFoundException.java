package org.tradepulse.supplier_service;

import java.util.UUID;

public class SupplierShopNotFoundException
        extends RuntimeException {

    public SupplierShopNotFoundException(
            UUID id
    ) {

        super(
                "Supplier-Shop relationship not found: "
                        + id
        );
    }
}
