package org.tradepulse.shop_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.shop_service.DayOfWeek;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopOperatingHours;

import java.util.List;

@Repository
public interface ShopOperatingHoursRepository
        extends JpaRepository<ShopOperatingHours, Long> {

    List<ShopOperatingHours> findByShop(Shop shop);

    List<ShopOperatingHours> findByDayOfWeek(DayOfWeek dayOfWeek);

}
