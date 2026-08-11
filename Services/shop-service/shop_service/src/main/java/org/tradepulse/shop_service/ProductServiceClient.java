package org.tradepulse.shop_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.shop_service.FeignConfig;
import org.tradepulse.shop_service.ProductSummaryResponse;

@FeignClient(
        name = "product-service",
        url = "${services.product.url}",
        configuration = FeignConfig.class
)
public interface ProductServiceClient {

    @GetMapping("/api/v1/products/shop/{shopId}")
    Page<ProductSummaryResponse> getProductsByShop(
            @PathVariable Long shopId,
            Pageable pageable
    );

}
