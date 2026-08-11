package org.tradepulse.supplier_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(
        name = "shop-service",
        url = "${services.shop-service.url}",
        configuration = FeignClientConfig.class
)
public interface ShopServiceClient {

    @GetMapping("/shops/{shopId}")
    ShopResponse getShop(
            @PathVariable UUID shopId
    );


    @GetMapping("/shops/{shopId}/exists")
    Boolean shopExists(
            @PathVariable UUID shopId
    );


    @GetMapping("/shops/{shopId}/status")
    ShopStatusResponse getShopStatus(
            @PathVariable UUID shopId
    );


    record ShopResponse(
            UUID id,
            String name,
            String ownerId,
            String city,
            String country,
            String status
    ) {}


    record ShopStatusResponse(
            UUID shopId,
            String status,
            Boolean active
    ) {}
}