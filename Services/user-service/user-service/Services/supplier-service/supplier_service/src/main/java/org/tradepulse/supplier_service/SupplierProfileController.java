package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.SupplierResponse;
import org.tradepulse.supplier_service.UpdateSupplierRequest;
import org.tradepulse.supplier_service.SupplierProfileService;

import java.util.UUID;

@RestController
@RequestMapping("/suppliers")
@RequiredArgsConstructor
public class SupplierProfileController {

    private final SupplierProfileService supplierProfileService;


    /*
     * ==========================================================
     * CURRENT SUPPLIER PROFILE
     * ==========================================================
     */

    @GetMapping("/me")
    public ResponseEntity<SupplierResponse> getMyProfile(
            Authentication authentication
    ) {

        UUID userId =
                UUID.fromString(
                        authentication.getName()
                );

        return ResponseEntity.ok(
                supplierProfileService.getMyProfile(
                        userId
                )
        );
    }


    /*
     * ==========================================================
     * UPDATE CURRENT SUPPLIER PROFILE
     * ==========================================================
     */

    @PutMapping("/me")
    public ResponseEntity<SupplierResponse> updateMyProfile(
            Authentication authentication,

            @Valid
            @RequestBody
            UpdateSupplierRequest request
    ) {

        UUID userId =
                UUID.fromString(
                        authentication.getName()
                );

        return ResponseEntity.ok(
                supplierProfileService.updateMyProfile(
                        userId,
                        request
                )
        );
    }
}
