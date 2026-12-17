package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.CreateSupplierShopRequest;
import org.tradepulse.supplier_service.SupplierShopResponse;
import org.tradepulse.supplier_service.SupplierShopService;

import java.util.UUID;

@RestController
@RequestMapping("/suppliers/{supplierId}/shops")
@RequiredArgsConstructor
public class SupplierShopController {

    private final SupplierShopService supplierShopService;


    /*
     * ==========================================================
     * REQUEST SHOP RELATIONSHIP
     * ==========================================================
     */

    @PostMapping
    public ResponseEntity<SupplierShopResponse>
    requestRelationship(

            @PathVariable UUID supplierId,

            @Valid
            @RequestBody
            CreateSupplierShopRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        supplierShopService
                                .requestRelationship(
                                        supplierId,
                                        request
                                )
                );
    }


    /*
     * ==========================================================
     * GET SUPPLIER SHOPS
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<Page<SupplierShopResponse>>
    getSupplierRelationships(

            @PathVariable UUID supplierId,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        Math.max(page, 0),
                        Math.min(
                                Math.max(size, 1),
                                100
                        ),
                        Sort.by(
                                Sort.Direction.DESC,
                                "createdAt"
                        )
                );

        return ResponseEntity.ok(
                supplierShopService
                        .getSupplierRelationships(
                                supplierId,
                                pageable
                        )
        );
    }

    @PatchMapping(
            "/shops/{relationshipId}/preferred"
    )
    public ResponseEntity<SupplierShopResponse>
    setPreferred(

            @PathVariable UUID relationshipId,

            @RequestParam boolean preferred
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .setPreferredSupplier(
                                relationshipId,
                                preferred
                        )
        );
    }


    /*
     * ==========================================================
     * GET ONE
     * ==========================================================
     */

    @GetMapping("/{relationshipId}")
    public ResponseEntity<SupplierShopResponse>
    getRelationship(

            @PathVariable UUID relationshipId
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .getRelationship(
                                relationshipId
                        )
        );
    }


    /*
     * ==========================================================
     * APPROVE
     * ==========================================================
     */

    @PatchMapping("/{relationshipId}/approve")
    public ResponseEntity<SupplierShopResponse>
    approveRelationship(

            @PathVariable UUID relationshipId
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .approveRelationship(
                                relationshipId
                        )
        );
    }


    /*
     * ==========================================================
     * REJECT
     * ==========================================================
     */

    @PatchMapping("/{relationshipId}/reject")
    public ResponseEntity<SupplierShopResponse>
    rejectRelationship(

            @PathVariable UUID relationshipId
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .rejectRelationship(
                                relationshipId
                        )
        );
    }


    /*
     * ==========================================================
     * SUSPEND
     * ==========================================================
     */

    @PatchMapping("/{relationshipId}/suspend")
    public ResponseEntity<SupplierShopResponse>
    suspendRelationship(

            @PathVariable UUID relationshipId
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .suspendRelationship(
                                relationshipId
                        )
        );
    }


    /*
     * ==========================================================
     * TERMINATE
     * ==========================================================
     */

    @PatchMapping("/{relationshipId}/terminate")
    public ResponseEntity<SupplierShopResponse>
    terminateRelationship(

            @PathVariable UUID relationshipId
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .terminateRelationship(
                                relationshipId
                        )
        );
    }


    /*
     * ==========================================================
     * PREFERRED SUPPLIER
     * ==========================================================
     */

    @PatchMapping("/{relationshipId}/preferred")
    public ResponseEntity<SupplierShopResponse>
    setPreferredSupplier(

            @PathVariable UUID relationshipId,

            @RequestParam boolean preferred
    ) {

        return ResponseEntity.ok(
                supplierShopService
                        .setPreferredSupplier(
                                relationshipId,
                                preferred
                        )
        );
    }
}
