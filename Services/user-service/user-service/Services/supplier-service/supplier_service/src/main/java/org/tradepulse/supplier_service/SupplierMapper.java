package org.tradepulse.supplier_service;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.tradepulse.supplier_service.SupplierResponse;
import org.tradepulse.supplier_service.SupplierSummaryResponse;
import org.tradepulse.supplier_service.UpdateSupplierRequest;
import org.tradepulse.supplier_service.Supplier;

@Mapper(componentModel = "spring")
public interface SupplierMapper {

    SupplierResponse toResponse(
            Supplier supplier
    );

    SupplierSummaryResponse toSummaryResponse(
            Supplier supplier
    );

    void updateEntity(
            UpdateSupplierRequest request,
            @MappingTarget Supplier supplier
    );
}