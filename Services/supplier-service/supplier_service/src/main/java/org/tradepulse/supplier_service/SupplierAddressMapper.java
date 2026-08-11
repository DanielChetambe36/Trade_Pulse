package org.tradepulse.supplier_service;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.tradepulse.supplier_service.CreateSupplierAddressRequest;
import org.tradepulse.supplier_service.SupplierAddressResponse;
import org.tradepulse.supplier_service.UpdateSupplierAddressRequest;
import org.tradepulse.supplier_service.SupplierAddress;

@Mapper(componentModel = "spring")
public interface SupplierAddressMapper {

    SupplierAddressResponse toResponse(
            SupplierAddress address
    );

    SupplierAddress toEntity(
            CreateSupplierAddressRequest request
    );

    void updateEntity(
            UpdateSupplierAddressRequest request,
            @MappingTarget SupplierAddress address
    );
}
