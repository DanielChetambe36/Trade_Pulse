package org.tradepulse.shop_service;

import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.shop_service.UpdateShopRequest;
import org.tradepulse.shop_service.ChangePasswordRequest;
import org.tradepulse.shop_service.VerificationRequest;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.ShopProfileResponse;
import org.tradepulse.shop_service.VerificationResponse;

public interface ShopProfileService {

    ShopProfileResponse getCurrentShop();

    ShopProfileResponse updateProfile(UpdateShopRequest request);

    void changePassword(ChangePasswordRequest request);

    ShopResponse uploadLogo(MultipartFile file);

    VerificationResponse verifyShop(VerificationRequest request);

}
