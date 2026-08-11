package org.tradepulse.courier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.auth.AuthenticationRequest;
import org.tradepulse.courier_service.dto.auth.AuthenticationResponse;
import org.tradepulse.courier_service.dto.auth.CourierRegistrationRequest;
import org.tradepulse.courier_service.service.AuthenticationService;

@RestController
@RequestMapping("/couriers/auth")
@RequiredArgsConstructor
public class CourierAuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @Valid @RequestBody CourierRegistrationRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authenticationService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @Valid @RequestBody AuthenticationRequest request
    ) {

        return ResponseEntity.ok(
                authenticationService.authenticate(request)
        );
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<AuthenticationResponse> refreshToken(
            @RequestHeader("Authorization") String bearerToken
    ) {

        return ResponseEntity.ok(
                authenticationService.refreshToken(bearerToken)
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {

        authenticationService.logout();

        return ResponseEntity.noContent().build();
    }

}
