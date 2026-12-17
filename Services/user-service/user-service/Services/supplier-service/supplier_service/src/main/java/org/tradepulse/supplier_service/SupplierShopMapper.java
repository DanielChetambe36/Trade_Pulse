package org.tradepulse.supplier_service;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.tradepulse.supplier_service.CreateSupplierShopRequest;
import org.tradepulse.supplier_service.SupplierShopResponse;
import org.tradepulse.supplier_service.SupplierShop;

@Mapper(componentModel = "spring")
public interface SupplierShopMapper {

    SupplierShopResponse toResponse(
            SupplierShop supplierShop
    );


    SupplierShop toEntity(
            CreateSupplierShopRequest request
    );
}
