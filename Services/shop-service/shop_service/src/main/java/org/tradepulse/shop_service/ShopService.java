package org.tradepulse.shop_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.shop_service.ShopResponse;

public interface ShopService {

    Page<ShopResponse> getAllShops(Pageable pageable);

    ShopResponse getShopById(Long id);

    Page<ShopResponse> searchShops(
            String keyword,
            Pageable pageable
    );

    Page<ShopResponse> getNearbyShops(
            Double latitude,
            Double longitude,
            Double radius,
            Pageable pageable
    );

    Page<?> getShopProducts(
            Long shopId,
            Pageable pageable
    );

}
