package org.tradepulse.shop_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.shop_service.CreateShopRequest;
import org.tradepulse.shop_service.UpdateShopRequest;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopStatus;
import org.tradepulse.shop_service.ResourceAlreadyExistsException;
import org.tradepulse.shop_service.ResourceNotFoundException;
import org.tradepulse.shop_service.ShopMapper;
import org.tradepulse.shop_service.ShopRepository;
import org.tradepulse.shop_service.ShopManagementService;

@Service
@RequiredArgsConstructor
@Transactional
public class ShopManagementServiceImpl implements ShopManagementService {
    private final ShopRepository shopRepository;
    private final ShopMapper shopMapper;

    @Override
    public ShopResponse createShop(CreateShopRequest request) {
        if (shopRepository.existsByOwnerId(request.getOwnerId())) {
            throw new ResourceAlreadyExistsException(
                    "Owner already has a shop."
            );
        }

        if (shopRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException(
                    "Email already exists."
            );
        }

        if (shopRepository.existsByPhone(request.getPhone())) {
            throw new ResourceAlreadyExistsException(
                    "Phone already exists."
            );
        }

        Shop shop = shopMapper.toEntity(request);

        shop.setStatus(ShopStatus.PENDING);

        Shop saved = shopRepository.save(shop);

        // kafkaPublisher.publish(new ShopCreatedEvent(saved));

        return shopMapper.toResponse(saved);
    }

    @Override
    public ShopResponse updateShop(
            Long shopId,
            UpdateShopRequest request) {

        Shop shop = shopRepository
                .findById(shopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Shop not found."
                        ));

        shopMapper.updateEntity(request, shop);

        Shop updated = shopRepository.save(shop);

        return shopMapper.toResponse(updated);
    }

    @Override
    public void deleteShop(Long shopId) {

        Shop shop = shopRepository
                .findById(shopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Shop not found."
                        ));

        shop.setDeleted(true);

        shop.setActive(false);

        shop.setStatus(ShopStatus.CLOSED);

        shopRepository.save(shop);

    }

    @Override
    public ShopResponse activateShop(Long shopId) {

        Shop shop = shopRepository
                .findById(shopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Shop not found."
                        ));

        shop.setActive(true);

        shop.setStatus(ShopStatus.ACTIVE);

        Shop saved = shopRepository.save(shop);

        // kafkaPublisher.publish(new ShopActivatedEvent(saved));

        return shopMapper.toResponse(saved);

    }

    @Override
    public ShopResponse suspendShop(Long shopId) {

        Shop shop = shopRepository
                .findById(shopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Shop not found."
                        ));

        shop.setActive(false);

        shop.setStatus(ShopStatus.SUSPENDED);

        Shop saved = shopRepository.save(shop);

        // kafkaPublisher.publish(new ShopSuspendedEvent(saved));

        return shopMapper.toResponse(saved);

    }


}