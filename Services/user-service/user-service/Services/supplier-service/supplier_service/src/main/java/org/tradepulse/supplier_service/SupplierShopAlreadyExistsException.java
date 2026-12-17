package org.tradepulse.supplier_service;

import java.util.UUID;

public class SupplierShopAlreadyExistsException
        extends RuntimeException {

    public SupplierShopAlreadyExistsException(
            UUID supplierId,
            UUID shopId
    ) {

        super(
                "Supplier already has a relationship with shop: "
                        + shopId
        );
    }
}
