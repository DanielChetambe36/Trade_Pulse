package org.tradepulse.shop_service;

import org.tradepulse.shop_service.CreateShopRequest;
import org.tradepulse.shop_service.UpdateShopRequest;
import org.tradepulse.shop_service.ShopResponse;

public interface ShopManagementService {

    ShopResponse createShop(CreateShopRequest request);

    ShopResponse updateShop(
            Long shopId,
            UpdateShopRequest request
    );

    void deleteShop(Long shopId);

    ShopResponse activateShop(Long shopId);

    ShopResponse suspendShop(Long shopId);

}