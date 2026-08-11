package org.tradePulse.cartService;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.tradePulse.cartService.ShippingEstimateRequest;
import org.tradePulse.cartService.ShippingEstimateResponse;

@FeignClient(
        name = "shipping-service",
        path = "/shipping"
)
public interface ShippingClient {

    @PostMapping("/estimate")
    ShippingEstimateResponse estimate(
            @RequestBody ShippingEstimateRequest request
    );

}