package org.tradePulse.cartService;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@FeignClient(
        name = "product-service",
        path = "/products"
)
public interface ProductClient {

    @GetMapping("/{productId}")
    ProductResponse getProduct(
            @PathVariable UUID productId
    );

}
