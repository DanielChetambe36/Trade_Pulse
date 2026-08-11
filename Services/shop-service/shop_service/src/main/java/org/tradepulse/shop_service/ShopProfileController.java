package org.tradepulse.shop_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.shop_service.UpdateShopRequest;
import org.tradepulse.shop_service.ChangePasswordRequest;
import org.tradepulse.shop_service.VerificationRequest;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.ShopProfileResponse;
import org.tradepulse.shop_service.VerificationResponse;
import org.tradepulse.shop_service.ShopProfileService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shops/profile")
public class ShopProfileController {

    private final ShopProfileService shopProfileService;

    /**
     * Current shop profile
     */
    @GetMapping
    public ShopProfileResponse getProfile() {
        return shopProfileService.getCurrentShop();
    }

    /**
     * Update profile
     */
    @PutMapping
    public ShopProfileResponse updateProfile(
            @Valid
            @RequestBody
            UpdateShopRequest request
    ) {
        return shopProfileService.updateProfile(request);
    }

    /**
     * Change password
     */
    @PutMapping("/password")
    public void changePassword(
            @Valid
            @RequestBody
            ChangePasswordRequest request
    ) {
        shopProfileService.changePassword(request);
    }

    /**
     * Upload logo
     */
    @PostMapping("/logo")
    public ShopResponse uploadLogo(
            @RequestParam MultipartFile file
    ) {
        return shopProfileService.uploadLogo(file);
    }

    /**
     * Verify shop
     */
    @PostMapping("/verify")
    public VerificationResponse verify(
            @Valid
            @RequestBody
            VerificationRequest request
    ) {
        return shopProfileService.verifyShop(request);
    }

}