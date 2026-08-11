package org.tradepulse.shop_service;

import org.mapstruct.Mapper;
import org.tradepulse.shop_service.ShopDocument;

@Mapper(config = MapperConfiguration.class)
public interface ShopDocumentMapper {

    ShopDocument toEntity(ShopDocument document);

}
