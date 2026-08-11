package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.CreateSupplierAddressRequest;
import org.tradepulse.supplier_service.SupplierAddressResponse;
import org.tradepulse.supplier_service.UpdateSupplierAddressRequest;
import org.tradepulse.supplier_service.SupplierAddressService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/suppliers/{supplierId}/addresses")
@RequiredArgsConstructor
public class SupplierAddressController {

    private final SupplierAddressService addressService;


    @PostMapping
    public ResponseEntity<SupplierAddressResponse> createAddress(
            @PathVariable UUID supplierId,

            @Valid
            @RequestBody
            CreateSupplierAddressRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        addressService.createAddress(
                                supplierId,
                                request
                        )
                );
    }


    @GetMapping
    public ResponseEntity<List<SupplierAddressResponse>>
    getAddresses(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                addressService.getAddresses(
                        supplierId
                )
        );
    }


    @GetMapping("/primary")
    public ResponseEntity<SupplierAddressResponse>
    getPrimaryAddress(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                addressService.getPrimaryAddress(
                        supplierId
                )
        );
    }


    @PutMapping("/{addressId}")
    public ResponseEntity<SupplierAddressResponse>
    updateAddress(

            @PathVariable UUID supplierId,

            @PathVariable UUID addressId,

            @Valid
            @RequestBody
            UpdateSupplierAddressRequest request
    ) {

        return ResponseEntity.ok(
                addressService.updateAddress(
                        supplierId,
                        addressId,
                        request
                )
        );
    }


    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(

            @PathVariable UUID supplierId,

            @PathVariable UUID addressId
    ) {

        addressService.deleteAddress(
                supplierId,
                addressId
        );

        return ResponseEntity
                .noContent()
                .build();
    }
}
