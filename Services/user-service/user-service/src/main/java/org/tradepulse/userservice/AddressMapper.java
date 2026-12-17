package org.tradepulse.userservice;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    // Convert request into Address entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Address toEntity(AddressRequest request);

    // Convert Address entity into response
    AddressResponse toResponse(Address address);

    // Update existing Address entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntity(
            AddressRequest request,
            @MappingTarget Address address
    );
}