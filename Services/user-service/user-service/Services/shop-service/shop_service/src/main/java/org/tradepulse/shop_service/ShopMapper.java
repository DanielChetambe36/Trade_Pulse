package org.tradepulse.shop_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.tradepulse.shop_service.ShopRegistrationRequest;
import org.tradepulse.shop_service.CreateShopRequest;
import org.tradepulse.shop_service.UpdateShopRequest;
import org.tradepulse.shop_service.ShopResponse;
import org.tradepulse.shop_service.Shop;

@Mapper(config = MapperConfiguration.class)
public interface ShopMapper {

    ShopResponse toResponse(Shop shop);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "verification", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "operatingHours", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Shop toEntity(ShopRegistrationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "verification", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "operatingHours", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Shop toEntity(CreateShopRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ownerId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "verification", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "operatingHours", ignore = true)
    void updateEntity(UpdateShopRequest request,
                      @MappingTarget Shop shop);
}