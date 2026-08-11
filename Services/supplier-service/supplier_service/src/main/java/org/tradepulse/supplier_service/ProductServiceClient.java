package org.tradepulse.supplier_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(
        name = "product-service",
        url = "${services.product-service.url}"
)
public interface ProductServiceClient {

    @GetMapping("/products/{productId}")
    ProductResponse getProduct(
            @PathVariable UUID productId
    );


    @GetMapping("/products/{productId}/exists")
    Boolean productExists(
            @PathVariable UUID productId
    );


    @GetMapping("/products/{productId}/status")
    ProductStatusResponse getProductStatus(
            @PathVariable UUID productId
    );


    record ProductResponse(
            UUID id,
            String name,
            String sku,
            String barcode,
            UUID categoryId,
            UUID brandId,
            String status
    ) {}


    record ProductStatusResponse(
            UUID productId,
            String status,
            Boolean published
    ) {}
}