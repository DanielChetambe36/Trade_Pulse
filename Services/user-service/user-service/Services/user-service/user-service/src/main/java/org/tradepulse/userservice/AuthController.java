package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<UserResponse> register( @RequestBody RegisterRequest request ) {
        return ResponseEntity.ok( authService.register(request) );
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        authService.logout();
        return ResponseEntity.ok( "Logged out successfully" );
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

