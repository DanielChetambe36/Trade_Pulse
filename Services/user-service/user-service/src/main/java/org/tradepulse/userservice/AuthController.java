package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login( @RequestBody LoginRequest request ) {
        return ResponseEntity.ok( authService.login(request) );
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        UserResponse response = authService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @Valid @RequestBody LogoutRequest request) {

        authService.logout(
                request.getAccessToken(),
                request.getRefreshToken()
        );

        return ResponseEntity.ok("Logged out successfully");
    }


    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refreshToken( @RequestBody RefreshTokenRequest request ) {
        return ResponseEntity.ok( authService.refreshToken( request.getRefreshToken() ) );
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword( @RequestBody ForgotPasswordRequest request ) {
        authService.forgotPassword( request.getEmail() );
        return ResponseEntity.ok( "Password reset instructions sent" );
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword( @RequestBody ResetPasswordRequest request ) {
        authService.resetPassword(request);
        return ResponseEntity.ok( "Password reset successfully" );
    }

    @PostMapping("/verify-email")
    public ResponseEntity<String> verifyEmail( @RequestBody VerificationRequest request ) {
        authService.verifyEmail( request.getToken() );
        return ResponseEntity.ok( "Email verified successfully" );
    }

    @PostMapping("/resend-verification")
    public ResponseEntity<String> resendVerification( @RequestBody ForgotPasswordRequest request ) {
        authService.resendVerification( request.getEmail() );
        return ResponseEntity.ok( "Verification email sent" );
    }
}

