package org.tradepulse.shop_service;

import org.tradepulse.shop_service.RefreshTokenRequest;
import org.tradepulse.shop_service.ShopLoginRequest;
import org.tradepulse.shop_service.ShopRegistrationRequest;
import org.tradepulse.shop_service.JwtResponse;
import org.tradepulse.shop_service.ShopLoginResponse;

public interface ShopAuthService {

    ShopLoginResponse registerShop(ShopRegistrationRequest request);

    ShopLoginResponse loginShop(ShopLoginRequest request);

    void logoutShop();

    JwtResponse refreshToken(RefreshTokenRequest request);

}
