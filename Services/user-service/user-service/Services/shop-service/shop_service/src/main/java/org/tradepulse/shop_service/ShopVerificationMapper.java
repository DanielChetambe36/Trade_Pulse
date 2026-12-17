package org.tradepulse.shop_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tradepulse.shop_service.VerificationRequest;
import org.tradepulse.shop_service.ShopVerification;

@Mapper(config = MapperConfiguration.class)
public interface ShopVerificationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "shop", ignore = true)
    @Mapping(target = "reviewedBy", ignore = true)
    @Mapping(target = "reviewComments", ignore = true)
    @Mapping(target = "reviewedAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "documents", ignore = true)
    ShopVerification toEntity(VerificationRequest request);

}
