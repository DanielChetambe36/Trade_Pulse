package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.Date;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RevokedTokenRepository revokedTokenRepository;

    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException( "Email already registered" );
        }
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.CUSTOMER)
                .emailVerified(false)
                .twoFactorEnabled(false)
                .verificationToken( UUID.randomUUID().toString() )
                .build();
        User savedUser = userRepository.save(user);

        return mapToUserResponse(savedUser);
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException( "Invalid email or Password" ));
        if (!passwordEncoder.matches( request.getPassword(), user.getPassword() )) {
            throw new RuntimeException( "Invalid email or password" );
        }
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return new LoginResponse( accessToken, refreshToken, "Bearer", mapToUserResponse(user) );
    }


    @Transactional
    public void logout(String accessToken, String refreshToken) {

        revokeToken(accessToken, "ACCESS");
        revokeToken(refreshToken, "REFRESH");
    }

    private void revokeToken(String token, String expectedType) {

        String actualType = jwtService.extractClaim(
                token,
                claims -> claims.get("type", String.class)
        );

        if (!expectedType.equals(actualType)) {
            throw new IllegalArgumentException("Invalid token type");
        }

        String tokenId = jwtService.extractTokenId(token);

        if (tokenId == null || tokenId.isBlank()) {
            throw new IllegalArgumentException("Invalid token");
        }

        if (!revokedTokenRepository.existsByTokenId(tokenId)) {

            RevokedToken revokedToken = RevokedToken.builder()
                    .tokenId(tokenId)
                    .expiresAt(
                            jwtService.extractExpiration(token).toInstant()
                    )
                    .revokedAt(Instant.now())
                    .build();

            revokedTokenRepository.save(revokedToken);
        }
    }



    public LoginResponse refreshToken(String refreshToken) {

        // Extract the JWT ID.
        String tokenId = jwtService.extractTokenId(refreshToken);

        // Reject revoked refresh tokens.
        if (revokedTokenRepository.existsByTokenId(tokenId)) {
            throw new RuntimeException("Refresh token has been revoked");
        }

        // Validate token expiration and extract user identity.
        String email = jwtService.extractUsername(refreshToken);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        // Generate a new access token.
        String newAccessToken = jwtService.generateAccessToken(user);

        // Keep the existing refresh token.
        return new LoginResponse(
                newAccessToken,
                refreshToken,
                "Bearer",
                mapToUserResponse(user)
        );
    }


    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        user.setPasswordResetToken( UUID.randomUUID().toString() );

        userRepository.save(user);

        // Send reset email here
    }

    public void resetPassword( ResetPasswordRequest request ) {
        User user = userRepository.findByPasswordResetToken( request.getToken() ).orElseThrow();
        user.setPassword( passwordEncoder.encode( request.getNewPassword() ) );
        user.setPasswordResetToken(null);

        userRepository.save(user);
    }

    public void verifyEmail(String token) {
        User user = userRepository.findByVerificationToken(token).orElseThrow();
        user.setEmailVerified(true);
        user.setVerificationToken(null);

        userRepository.save(user);
    }

    public void resendVerification(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        user.setVerificationToken( UUID.randomUUID().toString() );

        userRepository.save(user);

        // Send verification email here
    }

    private UserResponse mapToUserResponse(User user) {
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

