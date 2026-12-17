package org.tradePulse.cartService;

import org.tradePulse.cartService.Cart;

public interface CartCalculationService {

    /**
     * Recalculate every monetary value in the cart.
     */
    void calculate(Cart cart);

}
