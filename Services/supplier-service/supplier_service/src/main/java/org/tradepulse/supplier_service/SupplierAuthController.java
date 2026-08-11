package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.SupplierAuthResponse;
import org.tradepulse.supplier_service.SupplierLoginRequest;
import org.tradepulse.supplier_service.SupplierRegisterRequest;
import org.tradepulse.supplier_service.SupplierAuthService;

@RestController
@RequestMapping("/suppliers/auth")
@RequiredArgsConstructor
public class SupplierAuthController {

    private final SupplierAuthService supplierAuthService;


    /*
     * ==========================================================
     * REGISTER
     * ==========================================================
     */

    @PostMapping("/register")
    public ResponseEntity<SupplierAuthResponse> register(
            @Valid
            @RequestBody
            SupplierRegisterRequest request
    ) {

        SupplierAuthResponse response =
                supplierAuthService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    /*
     * ==========================================================
     * LOGIN
     * ==========================================================
     */

    @PostMapping("/login")
    public ResponseEntity<SupplierAuthResponse> login(
            @Valid
            @RequestBody
            SupplierLoginRequest request
    ) {

        return ResponseEntity.ok(
                supplierAuthService.login(request)
        );
    }
}
