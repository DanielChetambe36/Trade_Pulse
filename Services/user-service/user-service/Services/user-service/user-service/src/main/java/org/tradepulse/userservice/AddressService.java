package org.tradepulse.userservice;

import org.tradepulse.userservice.AddressRequest;
import org.tradepulse.userservice.AddressResponse;

import java.util.List;
import java.util.UUID;

public interface AddressService {

    List<AddressResponse> getAddresses();

    AddressResponse getDefaultAddress();

    AddressResponse addAddress(AddressRequest request);

    AddressResponse updateAddress(
            UUID id,
            AddressRequest request);

    void deleteAddress(UUID id);

    AddressResponse setDefaultAddress(UUID id);

}
