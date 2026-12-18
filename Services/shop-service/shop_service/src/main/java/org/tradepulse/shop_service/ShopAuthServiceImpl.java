
package org.tradepulse.shop_service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class ShopAuthServiceImpl implements ShopAuthService {

    private final ShopRepository shopRepository;
    private final ShopMapper shopMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public ShopLoginResponse registerShop(
            ShopRegistrationRequest request) {

        if (shopRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }

        if (shopRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException(
                    "Phone already exists"
            );
        }

        Shop shop = shopMapper.toEntity(request);

        shop.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        Shop saved = shopRepository.save(shop);

        // Token generation must be added to JwtService.
        // The existing JwtService does not currently expose it.

        throw new UnsupportedOperationException(
                "JWT generation is not yet implemented in JwtService"
        );
    }

    @Override
    public ShopLoginResponse loginShop(
            ShopLoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        Shop shop = shopRepository
                .findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Shop")
                );

        throw new UnsupportedOperationException(
                "JWT generation is not yet implemented in JwtService"
        );
    }

    @Override
    public void logoutShop() {
        // Logout implementation can be added when token
        // revocation is implemented.
    }

    @Override
    public JwtResponse refreshToken(
            RefreshTokenRequest request) {

        String token = request.getRefreshToken();

        // Extract and validate the token using existing JwtService.
        var claims = jwtService.extractAllClaims(token);

        String tokenType = claims.get("type", String.class);

        if (!"REFRESH".equals(tokenType)) {
            throw new InvalidTokenException();
        }

        String email = claims.getSubject();

        if (email == null || email.isBlank()) {
            throw new InvalidTokenException();
        }

        Shop shop = shopRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Shop")
                );

        throw new UnsupportedOperationException(
                "JWT generation is not yet implemented in JwtService"
        );
    }
}
