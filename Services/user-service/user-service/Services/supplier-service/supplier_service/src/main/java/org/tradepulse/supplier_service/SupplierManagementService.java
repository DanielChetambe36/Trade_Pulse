package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.UpdateSupplierStatusRequest;
import org.tradepulse.supplier_service.UpdateSupplierVerificationRequest;
import org.tradepulse.supplier_service.SupplierResponse;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplierMapper;
import org.tradepulse.supplier_service.SupplierRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierManagementService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;


    /*
     * ==========================================================
     * GET SUPPLIER
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public SupplierResponse getSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                getEntity(supplierId);

        return supplierMapper.toResponse(
                supplier
        );
    }


    /*
     * ==========================================================
     * GET ALL SUPPLIERS
     *
     * Management endpoint intentionally returns suppliers
     * regardless of public discovery status.
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierResponse> getAllSuppliers(
            Pageable pageable
    ) {

        return supplierRepository
                .findAll(pageable)
                .map(supplierMapper::toResponse);
    }


    /*
     * ==========================================================
     * GET BY STATUS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierResponse> getSuppliersByStatus(
            Supplier.SupplierStatus status,
            Pageable pageable
    ) {

        return supplierRepository
                .findByStatus(
                        status,
                        pageable
                )
                .map(supplierMapper::toResponse);
    }


    /*
     * ==========================================================
     * GET BY VERIFICATION STATUS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierResponse>
    getSuppliersByVerificationStatus(
            Supplier.SupplierVerificationStatus status,
            Pageable pageable
    ) {

        return supplierRepository
                .findByVerificationStatus(
                        status,
                        pageable
                )
                .map(supplierMapper::toResponse);
    }


    /*
     * ==========================================================
     * UPDATE STATUS
     * ==========================================================
     */

    @Transactional
    public SupplierResponse updateStatus(
            UUID supplierId,
            UpdateSupplierStatusRequest request
    ) {

        Supplier supplier =
                getEntity(supplierId);

        supplier.setStatus(
                request.getStatus()
        );

        Supplier updated =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(
                updated
        );
    }


    /*
     * ==========================================================
     * UPDATE VERIFICATION
     * ==========================================================
     */

    @Transactional
    public SupplierResponse updateVerification(
            UUID supplierId,
            UpdateSupplierVerificationRequest request
    ) {

        Supplier supplier =
                getEntity(supplierId);

        supplier.setVerificationStatus(
                request.getVerificationStatus()
        );

        Supplier updated =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(
                updated
        );
    }


    /*
     * ==========================================================
     * APPROVE SUPPLIER
     * ==========================================================
     */

    @Transactional
    public SupplierResponse approveSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                getEntity(supplierId);

        if (
                supplier.getVerificationStatus()
                        != Supplier.SupplierVerificationStatus.UNVERIFIED
                        &&
                        supplier.getVerificationStatus()
                                != Supplier.SupplierVerificationStatus.PENDING
        ) {
            throw new IllegalStateException(
                    "Supplier cannot be approved from the current verification state"
            );
        }

        supplier.setVerificationStatus(
                Supplier.SupplierVerificationStatus.VERIFIED
        );

        supplier.setStatus(
                Supplier.SupplierStatus.ACTIVE
        );

        Supplier updated =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * SUSPEND SUPPLIER
     * ==========================================================
     */

    @Transactional
    public SupplierResponse suspendSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                getEntity(supplierId);

        supplier.setStatus(
                Supplier.SupplierStatus.SUSPENDED
        );

        Supplier updated =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(
                updated
        );
    }


    /*
     * ==========================================================
     * BLOCK SUPPLIER
     * ==========================================================
     */

    @Transactional
    public SupplierResponse blockSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                getEntity(supplierId);

        supplier.setStatus(
                Supplier.SupplierStatus.BLOCKED
        );

        Supplier updated =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(
                updated
        );
    }


    /*
     * ==========================================================
     * DEACTIVATE
     * ==========================================================
     */

    @Transactional
    public SupplierResponse deactivateSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                getEntity(supplierId);

        supplier.setStatus(
                Supplier.SupplierStatus.INACTIVE
        );

        Supplier updated =
                supplierRepository.save(supplier);

        return supplierMapper.toResponse(
                updated
        );
    }


    /*
     * ==========================================================
     * DELETE
     *
     * We deliberately use hard deletion only as an administrative
     * operation. Normal supplier removal should be INACTIVE.
     * ==========================================================
     */

    @Transactional
    public void deleteSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                getEntity(supplierId);

        supplierRepository.delete(supplier);
    }


    /*
     * ==========================================================
     * INTERNAL ENTITY LOOKUP
     * ==========================================================
     */

    private Supplier getEntity(
            UUID supplierId
    ) {

        return supplierRepository
                .findById(supplierId)
                .orElseThrow(() ->
                        new SupplierNotFoundException(
                                supplierId
                        )
                );
    }
}
