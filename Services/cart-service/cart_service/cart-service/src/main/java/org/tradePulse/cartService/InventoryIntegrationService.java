package org.tradePulse.cartService;

import java.util.UUID;

public interface InventoryIntegrationService {

    /**
     * Throws an exception if stock is insufficient.
     */
    void validateAvailability(
            UUID productId,
            Integer quantity
    );

    /**
     * Validates every cart item.
     */
    CartValidationDTO validateCart(Cart cart);

}