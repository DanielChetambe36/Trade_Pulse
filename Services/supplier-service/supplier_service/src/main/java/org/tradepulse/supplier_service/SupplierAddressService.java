package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.CreateSupplierAddressRequest;
import org.tradepulse.supplier_service.SupplierAddressResponse;
import org.tradepulse.supplier_service.UpdateSupplierAddressRequest;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierAddress;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplierAddressMapper;
import org.tradepulse.supplier_service.SupplierAddressRepository;
import org.tradepulse.supplier_service.SupplierRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierAddressService {

    private final SupplierAddressRepository addressRepository;
    private final SupplierRepository supplierRepository;
    private final SupplierAddressMapper addressMapper;


    /*
     * ==========================================================
     * CREATE
     * ==========================================================
     */

    @Transactional
    public SupplierAddressResponse createAddress(
            UUID supplierId,
            CreateSupplierAddressRequest request
    ) {

        ensureSupplierExists(supplierId);

        SupplierAddress address =
                addressMapper.toEntity(request);

        address.setSupplierId(supplierId);

        if (Boolean.TRUE.equals(request.getPrimary())) {

            clearPrimaryAddress(supplierId);
        }

        if (request.getPrimary() == null) {
            address.setPrimary(false);
        }

        SupplierAddress saved =
                addressRepository.save(address);

        return addressMapper.toResponse(saved);
    }


    /*
     * ==========================================================
     * GET ALL
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public List<SupplierAddressResponse> getAddresses(
            UUID supplierId
    ) {

        ensureSupplierExists(supplierId);

        return addressRepository
                .findBySupplierId(supplierId)
                .stream()
                .map(addressMapper::toResponse)
                .toList();
    }


    /*
     * ==========================================================
     * GET PRIMARY
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public SupplierAddressResponse getPrimaryAddress(
            UUID supplierId
    ) {

        ensureSupplierExists(supplierId);

        SupplierAddress address =
                addressRepository
                        .findBySupplierIdAndPrimaryTrue(
                                supplierId
                        )
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "Supplier does not have a primary address"
                                )
                        );

        return addressMapper.toResponse(address);
    }


    /*
     * ==========================================================
     * UPDATE
     * ==========================================================
     */

    @Transactional
    public SupplierAddressResponse updateAddress(
            UUID supplierId,
            UUID addressId,
            UpdateSupplierAddressRequest request
    ) {

        ensureSupplierExists(supplierId);

        SupplierAddress address =
                getAddress(
                        supplierId,
                        addressId
                );

        if (Boolean.TRUE.equals(request.getPrimary())) {
            clearPrimaryAddress(supplierId);
        }

        addressMapper.updateEntity(
                request,
                address
        );

        SupplierAddress updated =
                addressRepository.save(address);

        return addressMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * DELETE
     * ==========================================================
     */

    @Transactional
    public void deleteAddress(
            UUID supplierId,
            UUID addressId
    ) {

        SupplierAddress address =
                getAddress(
                        supplierId,
                        addressId
                );

        addressRepository.delete(address);
    }


    /*
     * ==========================================================
     * INTERNAL
     * ==========================================================
     */

    private SupplierAddress getAddress(
            UUID supplierId,
            UUID addressId
    ) {

        return addressRepository
                .findById(addressId)
                .filter(address ->
                        address.getSupplierId()
                                .equals(supplierId)
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Supplier address not found"
                        )
                );
    }


    private void ensureSupplierExists(
            UUID supplierId
    ) {

        if (!supplierRepository.existsById(supplierId)) {

            throw new SupplierNotFoundException(
                    supplierId
            );
        }
    }


    private void clearPrimaryAddress(
            UUID supplierId
    ) {

        addressRepository
                .findBySupplierIdAndPrimaryTrue(
                        supplierId
                )
                .ifPresent(existing -> {

                    existing.setPrimary(false);

                    addressRepository.save(existing);
                });
    }
}
