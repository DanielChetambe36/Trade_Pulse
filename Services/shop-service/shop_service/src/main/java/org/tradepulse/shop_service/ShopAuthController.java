
package org.tradepulse.shop_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shops/auth")
@RequiredArgsConstructor
public class ShopAuthController {

    private final ShopAuthService shopAuthService;

    // Register a new shop
    @PostMapping("/register")
    public ResponseEntity<ShopLoginResponse> registerShop(
            @Valid @RequestBody ShopRegistrationRequest request) {

        ShopLoginResponse response =
                shopAuthService.registerShop(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Login an existing shop
    @PostMapping("/login")
    public ResponseEntity<ShopLoginResponse> loginShop(
            @Valid @RequestBody ShopLoginRequest request) {

        ShopLoginResponse response =
                shopAuthService.loginShop(request);

        return ResponseEntity.ok(response);
    }

    // Logout the current shop
    @PostMapping("/logout")
    public ResponseEntity<Void> logoutShop() {

        shopAuthService.logoutShop();

        return ResponseEntity.noContent().build();
    }
}
