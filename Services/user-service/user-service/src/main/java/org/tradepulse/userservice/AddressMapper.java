package org.tradepulse.userservice;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.tradepulse.userservice.AddressRequest;
import org.tradepulse.userservice.AddressResponse;
import org.tradepulse.userservice.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    Address toEntity(AddressRequest request);

    AddressResponse toResponse(Address address);

    void updateEntity(
            AddressRequest request,
            @MappingTarget Address address);

}
