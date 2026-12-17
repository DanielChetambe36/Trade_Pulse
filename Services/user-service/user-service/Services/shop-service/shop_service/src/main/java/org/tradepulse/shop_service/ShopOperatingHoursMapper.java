package org.tradepulse.shop_service;

import org.mapstruct.Mapper;
import org.tradepulse.shop_service.ShopOperatingHours;

@Mapper(config = MapperConfiguration.class)
public interface ShopOperatingHoursMapper {

    ShopOperatingHours toEntity(ShopOperatingHours hours);

}