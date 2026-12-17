package org.tradepulse.shop_service;

import org.mapstruct.Mapper;
import org.tradepulse.shop_service.ShopAddress;

@Mapper(config = MapperConfiguration.class)
public interface ShopAddressMapper {

    ShopAddress toEntity(ShopAddress address);

}
