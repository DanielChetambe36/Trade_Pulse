package org.tradepulse.shop_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopStatus;
import org.tradepulse.shop_service.ResourceNotFoundException;
import org.tradepulse.shop_service.ShopMapper;
import org.tradepulse.shop_service.ShopRepository;
import org.tradepulse.shop_service.ShopService;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ShopServiceImpl implements ShopService {

    private final ShopRepository shopRepository;

    private final ShopMapper shopMapper;

    private final ProductServiceClient productServiceClient;

    @Override
    public Page<ShopResponse> getAllShops(Pageable pageable) {

        return shopRepository
                .findByStatus(ShopStatus.ACTIVE, pageable)
                .map(shopMapper::toResponse);

    }

    @Override
    public ShopResponse getShopById(Long id) {

        Shop shop = shopRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Shop not found."
                        ));

        return shopMapper.toResponse(shop);

    }

    @Override
    public Page<ShopResponse> searchShops(
            String keyword,
            Pageable pageable) {

        return shopRepository
                .search(keyword, pageable)
                .map(shopMapper::toResponse);

    }

    @Override
    public Page<ShopResponse> getNearbyShops(
            Double latitude,
            Double longitude,
            Double radius,
            Pageable pageable) {

        return shopRepository
                .findNearbyShops(
                        latitude,
                        longitude,
                        radius,
                        pageable
                )
                .map(shopMapper::toResponse);

    }

    @Override
    public Page<ProductSummaryResponse> getShopProducts(
            Long shopId,
            Pageable pageable) {

        return productServiceClient
                .getProductsByShop(shopId, pageable);

    }

}