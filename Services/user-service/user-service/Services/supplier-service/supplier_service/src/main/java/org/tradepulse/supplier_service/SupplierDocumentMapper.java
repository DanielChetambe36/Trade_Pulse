package org.tradepulse.supplier_service;

import org.mapstruct.Mapper;
import org.tradepulse.supplier_service.CreateSupplierDocumentRequest;
import org.tradepulse.supplier_service.SupplierDocumentResponse;
import org.tradepulse.supplier_service.SupplierDocument;

@Mapper(componentModel = "spring")
public interface SupplierDocumentMapper {

    SupplierDocumentResponse toResponse(
            SupplierDocument document
    );

    SupplierDocument toEntity(
            CreateSupplierDocumentRequest request
    );
}
