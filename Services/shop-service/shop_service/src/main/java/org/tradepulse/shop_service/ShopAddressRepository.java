package org.tradepulse.shop_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopAddress;

import java.util.Optional;

@Repository
public interface ShopAddressRepository extends JpaRepository<ShopAddress, Long> {

    Optional<ShopAddress> findByShop(Shop shop);

}