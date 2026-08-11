package org.tradepulse.shop_service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.tradepulse.shop_service.DuplicateResourceException;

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
            throw new DuplicateResourceException("Email already exists");
        }

        if (shopRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Phone already exists");
        }

        Shop shop = shopMapper.toEntity(request);

        shop.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        Shop saved = shopRepository.save(shop);

        String accessToken =
                jwtService.generateAccessToken(saved);

        String refreshToken =
                jwtService.generateRefreshToken(saved);

        return ShopLoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .shop(shopMapper.toResponse(saved))
                .build();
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

        return ShopLoginResponse.builder()
                .accessToken(jwtService.generateAccessToken(shop))
                .refreshToken(jwtService.generateRefreshToken(shop))
                .shop(shopMapper.toResponse(shop))
                .build();
    }

    @Override
    public void logoutShop() {

    }

    @Override
    public JwtResponse refreshToken(
            RefreshTokenRequest request) {

        String token = request.getRefreshToken();

        if (!jwtService.isValidRefreshToken(token)) {
            throw new InvalidTokenException();
        }

        Shop shop =
                jwtService.extractShop(token);

        return JwtResponse.builder()
                .accessToken(
                        jwtService.generateAccessToken(shop)
                )
                .refreshToken(
                        jwtService.generateRefreshToken(shop)
                )
                .tokenType("Bearer")
                .build();
    }

}