package org.tradepulse.userservice;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.userservice.AddressRequest;
import org.tradepulse.userservice.AddressService;

import java.util.UUID;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping
    public ResponseEntity<?> getAddresses() {
        return ResponseEntity.ok(
                addressService.getAddresses()
        );
    }

    @GetMapping("/default")
    public ResponseEntity<?> getDefaultAddress() {
        return ResponseEntity.ok(
                addressService.getDefaultAddress()
        );
    }

    @PostMapping
    public ResponseEntity<?> addAddress(
            @Valid @RequestBody AddressRequest request) {

        return ResponseEntity.ok(
                addressService.addAddress(request)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAddress(
            @PathVariable UUID id,
            @Valid @RequestBody AddressRequest request) {

        return ResponseEntity.ok(
                addressService.updateAddress(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable UUID id) {

        addressService.deleteAddress(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/default")
    public ResponseEntity<?> setDefaultAddress(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                addressService.setDefaultAddress(id)
        );
    }

}
