package org.tradepulse.shop_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.ShopService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shops")
public class ShopController {

    private final ShopService shopService;

    /**
     * Get all shops
     */
    @GetMapping
    public Page<ShopResponse> getAllShops(Pageable pageable) {
        return shopService.getAllShops(pageable);
    }

    /**
     * Get shop by ID
     */
    @GetMapping("/{shopId}")
    public ShopResponse getShopById(
            @PathVariable Long shopId
    ) {
        return shopService.getShopById(shopId);
    }

    /**
     * Search shops
     */
    @GetMapping("/search")
    public Page<ShopResponse> searchShops(
            @RequestParam String query,
            Pageable pageable
    ) {
        return shopService.searchShops(query, pageable);
    }

    /**
     * Nearby shops
     */
    @GetMapping("/nearby")
    public Page<ShopResponse> nearbyShops(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "10") Double radius,
            Pageable pageable
    ) {
        return shopService.getNearbyShops(
                latitude,
                longitude,
                radius,
                pageable
        );
    }

    /**
     * Products sold by a shop
     */
    @GetMapping("/{shopId}/products")
    public Page<?> getShopProducts(
            @PathVariable Long shopId,
            Pageable pageable
    ) {
        return shopService.getShopProducts(
                shopId,
                pageable
        );
    }

}
