package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /* GET CURRENT USER PROFILE */
    public UserResponse getCurrentUserProfile() {
        User user = getAuthenticatedUser();
        return mapToUserResponse(user);
    }

    /* UPDATE PROFILE */
    public UserResponse updateProfile( UpdateProfileRequest request ) {
        User user = getAuthenticatedUser();

        if (request.getFirstName() != null) { user.setFirstName( request.getFirstName() );}
        if (request.getLastName() != null) { user.setLastName( request.getLastName() ); }
        if (request.getPhoneNumber() != null) { user.setPhoneNumber( request.getPhoneNumber() ); }

        User updatedUser = userRepository.save(user);

        return mapToUserResponse( updatedUser );
    }

    /* CHANGE PASSWORD */
    public void changePassword( ChangePasswordRequest request ) {
        User user = getAuthenticatedUser();

        /* Verify Current Password */
        boolean currentPasswordMatches = passwordEncoder.matches(
                request.getCurrentPassword(),
                user.getPassword()
        );
        if (!currentPasswordMatches) {
            throw new RuntimeException( "Current password is incorrect" );
        }

        /* Prevent Same Password */
        if ( passwordEncoder.matches(
                request.getNewPassword(),
                user.getPassword() ) ) {
            throw new RuntimeException( "New password must be different" );
        }

        /* Save New Password */
        user.setPassword( passwordEncoder.encode( request.getNewPassword() ) );

        userRepository.save(user);
    }

    /* ENABLE TWO-FACTOR AUTHENTICATION */
    public void enableTwoFactor() {
        User user = getAuthenticatedUser();

        user.setTwoFactorEnabled(true);

        userRepository.save(user);
    }

    /* DISABLE TWO-FACTOR AUTHENTICATION */
    public void disableTwoFactor() {
        User user = getAuthenticatedUser();

        user.setTwoFactorEnabled(false);

        userRepository.save(user);
    }

    /* GET AUTHENTICATED USER */
    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if ( authentication == null || !authentication.isAuthenticated() ) {
            throw new RuntimeException( "User is not authenticated" );
        }

        Object principal = authentication.getPrincipal();
        if (principal instanceof User user) { return user; }

        throw new RuntimeException( "Authenticated user not found" );
    }


    /* MAP USER TO RESPONSE */
    private UserResponse mapToUserResponse( User user ) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber(),
                user.getRole(),
                user.isEmailVerified(),
                user.isTwoFactorEnabled()
        );
    }
}
