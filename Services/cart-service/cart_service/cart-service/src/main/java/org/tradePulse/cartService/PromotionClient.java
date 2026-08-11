package org.tradePulse.cartService;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "promotion-service",
        path = "/promotions"
)
public interface PromotionClient {

    @PostMapping("/coupon/validate")
    ValidateCouponResponse validateCoupon(
            @RequestBody ValidateCouponRequest request
    );

}