package org.tradepulse.courier_service;

import org.mapstruct.Mapper;
import org.tradepulse.courier_service.dto.delivery.ProofOfDeliveryResponse;
import org.tradepulse.courier_service.entity.ProofOfDelivery;

@Mapper(componentModel = "spring")
public interface ProofOfDeliveryMapper {

    ProofOfDeliveryResponse toResponse(ProofOfDelivery entity);

}
