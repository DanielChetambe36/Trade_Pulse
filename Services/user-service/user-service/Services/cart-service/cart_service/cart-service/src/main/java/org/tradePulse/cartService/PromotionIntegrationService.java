package org.tradePulse.cartService;

public interface PromotionIntegrationService {

    Coupon validateCoupon(
            String couponCode,
            Cart cart
    );

}
