package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.SupplierResponse;
import org.tradepulse.supplier_service.UpdateSupplierRequest;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplierMapper;
import org.tradepulse.supplier_service.SupplierRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierProfileService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;


    /*
     * ==========================================================
     * GET CURRENT SUPPLIER
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public SupplierResponse getMyProfile(
            UUID userId
    ) {

        Supplier supplier =
                getSupplierByUserId(userId);

        return supplierMapper.toResponse(supplier);
    }


    /*
     * ==========================================================
     * UPDATE CURRENT SUPPLIER
     * ==========================================================
     */

    @Transactional
    public SupplierResponse updateMyProfile(
            UUID userId,
            UpdateSupplierRequest request
    ) {

        Supplier supplier =
                getSupplierByUserId(userId);

        supplierMapper.updateEntity(
                request,
                supplier
        );

        Supplier updatedSupplier =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(
                updatedSupplier
        );
    }


    /*
     * ==========================================================
     * INTERNAL LOOKUP
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Supplier getSupplierByUserId(
            UUID userId
    ) {

        return supplierRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new SupplierNotFoundException(
                                "Supplier profile not found for user: "
                                        + userId
                        )
                );
    }
}
