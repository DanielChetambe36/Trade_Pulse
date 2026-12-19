
package org.tradepulse.shop_service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShopAuthServiceImpl implements ShopAuthService {

    private final ShopRepository shopRepository;
    private final ShopMapper shopMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public ShopLoginResponse registerShop(
            ShopRegistrationRequest request) {

        // Check for duplicate email
        if (shopRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }

        // Check for duplicate phone
        if (shopRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException(
                    "Phone already exists"
            );
        }

        // Convert registration request into Shop entity
        Shop shop = shopMapper.toEntity(request);

        // Encode password before saving
        shop.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Save shop
        Shop saved = shopRepository.save(shop);

        // Return shop information without generating JWT
        return ShopLoginResponse.builder()
                .accessToken(null)
                .refreshToken(null)
                .shop(shopMapper.toResponse(saved))
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public ShopLoginResponse loginShop(
            ShopLoginRequest request) {

        // Authenticate shop credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Retrieve authenticated shop
        Shop shop = shopRepository
                .findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Shop")
                );

        // Return shop information
        // JWT generation is handled by User Service
        return ShopLoginResponse.builder()
                .accessToken(null)
                .refreshToken(null)
                .shop(shopMapper.toResponse(shop))
                .build();
    }

    @Override
    public void logoutShop() {

        // Clear current request authentication context
        SecurityContextHolder.clearContext();
    }

}
