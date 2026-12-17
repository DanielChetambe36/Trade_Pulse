package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    /* GET PROFILE */
    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile() {
        return ResponseEntity.ok( userService.getCurrentUserProfile() );
    }

    /* UPDATE PROFILE */
    @PutMapping("/profile")
    public ResponseEntity<UserResponse> updateProfile( @Valid @RequestBody UpdateProfileRequest request ) {
        return ResponseEntity.ok( userService.updateProfile( request ) );
    }

    /* CHANGE PASSWORD */
    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword( @Valid @RequestBody ChangePasswordRequest request ) {
        userService.changePassword( request );
        return ResponseEntity.ok( "Password changed successfully" );
    }

    /* ENABLE 2FA */
    @PostMapping("/2fa/enable")
    public ResponseEntity<String> enableTwoFactor() {
        userService.enableTwoFactor();
        return ResponseEntity.ok( "Two-factor authentication enabled" );
    }

    /* DISABLE 2FA */
    @PostMapping("/2fa/disable")
    public ResponseEntity<String> disableTwoFactor() {
        userService.disableTwoFactor();
        return ResponseEntity.ok( "Two-factor authentication disabled" );
    }
}