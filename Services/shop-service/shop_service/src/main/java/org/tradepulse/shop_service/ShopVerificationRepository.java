package org.tradepulse.shop_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopVerification;
import org.tradepulse.shop_service.VerificationStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShopVerificationRepository
        extends JpaRepository<ShopVerification, Long> {

    Optional<ShopVerification> findByShop(Shop shop);

    List<ShopVerification> findByStatus(VerificationStatus status);

}
