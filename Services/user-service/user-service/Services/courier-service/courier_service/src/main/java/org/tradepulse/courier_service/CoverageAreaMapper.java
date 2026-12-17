package org.tradepulse.courier_service;

import org.mapstruct.*;
import org.tradepulse.courier_service.dto.coverage.CoverageAreaRequest;
import org.tradepulse.courier_service.dto.coverage.CoverageAreaResponse;
import org.tradepulse.courier_service.entity.CoverageArea;

@Mapper(componentModel = "spring")
public interface CoverageAreaMapper {

    CoverageAreaResponse toResponse(CoverageArea entity);

    CoverageArea toEntity(CoverageAreaRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            CoverageAreaRequest request,
            @MappingTarget CoverageArea entity
    );

}
