package org.tradePulse.cartService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PromotionIntegrationServiceImpl
        implements PromotionIntegrationService {

    private final PromotionClient promotionClient;

    @Override
    public Coupon validateCoupon(
            String couponCode,
            Cart cart
    ) {

        ValidateCouponRequest request =
                ValidateCouponRequest.builder()
                        .couponCode(couponCode)
                        .cartTotal(cart.getSubtotal())
                        .build();

        ValidateCouponResponse response =
                promotionClient.validateCoupon(request);

        if (!response.isValid()) {
            throw new InvalidCouponException(
                    response.getMessage()
            );
        }

        return Coupon.builder()
                .code(response.getCouponCode())
                .discountType(response.getDiscountType())
                .discountValue(response.getDiscountValue())
                .build();

    }

}
