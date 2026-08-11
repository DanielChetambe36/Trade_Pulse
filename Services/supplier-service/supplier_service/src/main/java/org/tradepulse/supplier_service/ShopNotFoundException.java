package org.tradepulse.supplier_service;

import java.util.UUID;

public class ShopNotFoundException extends RuntimeException {

    public ShopNotFoundException(UUID shopId) {
        super("Shop not found: " + shopId);
    }
}
