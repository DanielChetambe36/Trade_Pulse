package org.tradepulse.supplier_service;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.tradepulse.supplier_service.CreateSupplyOfferRequest;
import org.tradepulse.supplier_service.SupplyOfferResponse;
import org.tradepulse.supplier_service.UpdateSupplyOfferRequest;
import org.tradepulse.supplier_service.SupplyOffer;

@Mapper(componentModel = "spring")
public interface SupplyOfferMapper {

    SupplyOfferResponse toResponse(
            SupplyOffer offer
    );

    SupplyOffer toEntity(
            CreateSupplyOfferRequest request
    );

    void updateEntity(
            UpdateSupplyOfferRequest request,
            @MappingTarget SupplyOffer offer
    );
}