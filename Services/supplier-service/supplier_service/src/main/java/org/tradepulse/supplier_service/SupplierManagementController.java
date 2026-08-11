package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.UpdateSupplierStatusRequest;
import org.tradepulse.supplier_service.UpdateSupplierVerificationRequest;
import org.tradepulse.supplier_service.SupplierResponse;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierManagementService;

import java.util.UUID;

@RestController
@RequestMapping("/suppliers/management")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class SupplierManagementController {

    private final SupplierManagementService supplierManagementService;


    /*
     * ==========================================================
     * GET ALL SUPPLIERS
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<Page<SupplierResponse>>
    getAllSuppliers(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size,

            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @RequestParam(defaultValue = "desc")
            String direction
    ) {

        Pageable pageable =
                createPageable(
                        page,
                        size,
                        sortBy,
                        direction
                );

        return ResponseEntity.ok(
                supplierManagementService
                        .getAllSuppliers(pageable)
        );
    }


    /*
     * ==========================================================
     * GET SUPPLIER
     * ==========================================================
     */

    @GetMapping("/{supplierId}")
    public ResponseEntity<SupplierResponse>
    getSupplier(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                supplierManagementService
                        .getSupplier(supplierId)
        );
    }


    /*
     * ==========================================================
     * GET BY STATUS
     * ==========================================================
     */

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<SupplierResponse>>
    getByStatus(

            @PathVariable
            Supplier.SupplierStatus status,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "createdAt"
                        )
                );

        return ResponseEntity.ok(
                supplierManagementService
                        .getSuppliersByStatus(
                                status,
                                pageable
                        )
        );
    }


    /*
     * ==========================================================
     * GET BY VERIFICATION STATUS
     * ==========================================================
     */

    @GetMapping(
            "/verification/{status}"
    )
    public ResponseEntity<Page<SupplierResponse>>
    getByVerificationStatus(

            @PathVariable
            Supplier.SupplierVerificationStatus status,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.DESC,
                                "createdAt"
                        )
                );

        return ResponseEntity.ok(
                supplierManagementService
                        .getSuppliersByVerificationStatus(
                                status,
                                pageable
                        )
        );
    }


    /*
     * ==========================================================
     * UPDATE STATUS
     * ==========================================================
     */

    @PatchMapping("/{supplierId}/status")
    public ResponseEntity<SupplierResponse>
    updateStatus(

            @PathVariable UUID supplierId,

            @Valid
            @RequestBody
            UpdateSupplierStatusRequest request
    ) {

        return ResponseEntity.ok(
                supplierManagementService.updateStatus(
                        supplierId,
                        request
                )
        );
    }


    /*
     * ==========================================================
     * UPDATE VERIFICATION
     * ==========================================================
     */

    @PatchMapping(
            "/{supplierId}/verification"
    )
    public ResponseEntity<SupplierResponse>
    updateVerification(

            @PathVariable UUID supplierId,

            @Valid
            @RequestBody
            UpdateSupplierVerificationRequest request
    ) {

        return ResponseEntity.ok(
                supplierManagementService.updateVerification(
                        supplierId,
                        request
                )
        );
    }


    /*
     * ==========================================================
     * APPROVE
     * ==========================================================
     */

    @PatchMapping("/{supplierId}/approve")
    public ResponseEntity<SupplierResponse>
    approveSupplier(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                supplierManagementService
                        .approveSupplier(supplierId)
        );
    }


    /*
     * ==========================================================
     * SUSPEND
     * ==========================================================
     */

    @PatchMapping("/{supplierId}/suspend")
    public ResponseEntity<SupplierResponse>
    suspendSupplier(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                supplierManagementService
                        .suspendSupplier(supplierId)
        );
    }


    /*
     * ==========================================================
     * BLOCK
     * ==========================================================
     */

    @PatchMapping("/{supplierId}/block")
    public ResponseEntity<SupplierResponse>
    blockSupplier(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                supplierManagementService
                        .blockSupplier(supplierId)
        );
    }


    /*
     * ==========================================================
     * DEACTIVATE
     * ==========================================================
     */

    @PatchMapping("/{supplierId}/deactivate")
    public ResponseEntity<SupplierResponse>
    deactivateSupplier(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                supplierManagementService
                        .deactivateSupplier(supplierId)
        );
    }


    /*
     * ==========================================================
     * HARD DELETE
     * ==========================================================
     */

    @DeleteMapping("/{supplierId}")
    public ResponseEntity<Void> deleteSupplier(
            @PathVariable UUID supplierId
    ) {

        supplierManagementService.deleteSupplier(
                supplierId
        );

        return ResponseEntity.noContent().build();
    }


    /*
     * ==========================================================
     * PAGINATION
     * ==========================================================
     */

    private Pageable createPageable(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        int safePage =
                Math.max(page, 0);

        int safeSize =
                Math.min(
                        Math.max(size, 1),
                        100
                );

        Sort.Direction sortDirection =
                "asc".equalsIgnoreCase(direction)
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC;

        return PageRequest.of(
                safePage,
                safeSize,
                Sort.by(
                        sortDirection,
                        sortBy
                )
        );
    }
}
