package org.tradepulse.shop_service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.access-token-expiration}")
    private long accessTokenExpiration;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    private final ShopRepository shopRepository;

    private SecretKey signingKey;

    @PostConstruct
    public void init() {
        signingKey = Keys.hmacShaKeyFor(
                secretKey.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateAccessToken(Shop shop) {
        return generateToken(shop, accessTokenExpiration);
    }

    public String generateRefreshToken(Shop shop) {
        return generateToken(shop, refreshTokenExpiration);
    }

    private String generateToken(Shop shop, long expiration) {

        return Jwts.builder()
                .subject(shop.getEmail())
                .claim("shopId", shop.getId())
                .claim("shopName", shop.getShopName())
                .claim("status", shop.getStatus().name())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(signingKey)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(
            String token,
            Function<Claims, T> resolver
    ) {
        return resolver.apply(extractAllClaims(token));
    }

    public Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration)
                .before(new Date());
    }

    public boolean isValidRefreshToken(String token) {
        return !isTokenExpired(token);
    }

    public Shop extractShop(String token) {

        String email = extractUsername(token);

        return shopRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shop not found"));
    }

    public boolean isTokenValid(
            String token,
            Shop shop
    ) {
        return extractUsername(token).equals(shop.getEmail())
                && !isTokenExpired(token);
    }

}