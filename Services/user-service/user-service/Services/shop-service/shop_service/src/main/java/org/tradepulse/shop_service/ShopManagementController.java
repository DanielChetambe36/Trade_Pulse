package org.tradepulse.shop_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.shop_service.CreateShopRequest;
import org.tradepulse.shop_service.UpdateShopRequest;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.ShopManagementService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shops")
public class ShopManagementController {

    private final ShopManagementService shopManagementService;

    /**
     * Create shop
     */
    @PostMapping
    public ShopResponse createShop(
            @Valid
            @RequestBody
            CreateShopRequest request
    ) {
        return shopManagementService.createShop(request);
    }

    /**
     * Update shop
     */
    @PutMapping("/{shopId}")
    public ShopResponse updateShop(
            @PathVariable Long shopId,
            @Valid
            @RequestBody
            UpdateShopRequest request
    ) {
        return shopManagementService.updateShop(
                shopId,
                request
        );
    }

    /**
     * Delete shop
     */
    @DeleteMapping("/{shopId}")
    public void deleteShop(
            @PathVariable Long shopId
    ) {
        shopManagementService.deleteShop(shopId);
    }

    /**
     * Activate shop
     */
    @PatchMapping("/{shopId}/activate")
    public ShopResponse activateShop(
            @PathVariable Long shopId
    ) {
        return shopManagementService.activateShop(shopId);
    }

    /**
     * Suspend shop
     */
    @PatchMapping("/{shopId}/suspend")
    public ShopResponse suspendShop(
            @PathVariable Long shopId
    ) {
        return shopManagementService.suspendShop(shopId);
    }

}