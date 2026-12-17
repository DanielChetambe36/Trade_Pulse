package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.userservice.AddressRequest;
import org.tradepulse.userservice.AddressResponse;
import org.tradepulse.userservice.Address;
import org.tradepulse.userservice.User;
import org.tradepulse.userservice.ResourceNotFoundException;
import org.tradepulse.userservice.AddressMapper;
import org.tradepulse.userservice.AddressRepository;
import org.tradepulse.userservice.UserRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final AddressMapper mapper;
    private final CurrentUserService currentUserService;

    @Override
    @Transactional(readOnly = true)
    public List<AddressResponse> getAddresses() {

        User user = currentUserService.getCurrentUser();

        return addressRepository.findByUser(user)
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public AddressResponse getDefaultAddress() {

        User user = currentUserService.getCurrentUser();

        Address address = addressRepository
                .findByUserAndDefaultAddressTrue(user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Default address not found"));

        return mapper.toResponse(address);

    }

    @Override
    public AddressResponse addAddress(AddressRequest request) {

        User user = currentUserService.getCurrentUser();

        if (Boolean.TRUE.equals(request.getDefaultAddress())) {
            clearDefaultAddress(user);
        }

        Address address = mapper.toEntity(request);
        address.setUser(user);

        return mapper.toResponse(
                addressRepository.save(address));

    }

    @Override
    public AddressResponse updateAddress(
            UUID id,
            AddressRequest request) {

        User user = currentUserService.getCurrentUser();

        Address address = findUserAddress(id, user);

        if (Boolean.TRUE.equals(request.getDefaultAddress())) {
            clearDefaultAddress(user);
        }

        mapper.updateEntity(request, address);

        return mapper.toResponse(
                addressRepository.save(address));

    }

    @Override
    public void deleteAddress(UUID id) {

        User user = currentUserService.getCurrentUser();

        addressRepository.delete(
                findUserAddress(id, user));

    }

    @Override
    public AddressResponse setDefaultAddress(UUID id) {

        User user = currentUserService.getCurrentUser();

        clearDefaultAddress(user);

        Address address = findUserAddress(id, user);

        address.setDefaultAddress(true);

        return mapper.toResponse(
                addressRepository.save(address));

    }

    private Address findUserAddress(
            UUID id,
            User user) {

        return addressRepository
                .findById(id)
                .filter(address ->
                        address.getUser().getId()
                                .equals(user.getId()))
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"));

    }

    private void clearDefaultAddress(User user) {

        addressRepository
                .findByUserAndDefaultAddressTrue(user)
                .ifPresent(address -> {

                    address.setDefaultAddress(false);

                    addressRepository.save(address);

                });

    }

}