package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.returnrequest.ReturnRequestDto;
import org.tradepulse.courier_service.dto.returnrequest.ReturnResponse;
import org.tradepulse.courier_service.entity.ReturnRequest;

@Mapper(componentModel = "spring")
public interface ReturnRequestMapper {

    ReturnResponse toResponse(ReturnRequest entity);

    ReturnRequest toEntity(ReturnRequestDto request);

}
