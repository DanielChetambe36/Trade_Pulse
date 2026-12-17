package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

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
                .role(Role.valueOf(request.getRole().toUpperCase()))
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
                .orElseThrow(() -> new RuntimeException( "Invalid email or password" ));
        if (!passwordEncoder.matches( request.getPassword(), user.getPassword() )) {
            throw new RuntimeException( "Invalid email or password" );
        }
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return new LoginResponse( accessToken, refreshToken, "Bearer", mapToUserResponse(user) );
    }

    public void logout() {
        // For stateless JWT authentication,
        // token invalidation can be handled
        // using token blacklisting or Redis.
    }

    public LoginResponse refreshToken( String refreshToken ) {
        String email = jwtService.extractUsername( refreshToken );
        User user = userRepository.findByEmail(email).orElseThrow();
        String newAccessToken = jwtService.generateAccessToken(user);

        return new LoginResponse( newAccessToken, refreshToken, "Bearer", mapToUserResponse(user));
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

