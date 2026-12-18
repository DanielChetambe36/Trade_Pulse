package org.tradepulse.shop_service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    private SecretKey signingKey;

    @PostConstruct
    public void init() {

        byte[] keyBytes =
                jwtSecret.getBytes(StandardCharsets.UTF_8);

        signingKey = Keys.hmacShaKeyFor(keyBytes);
    }

    // Verify the JWT signature and extract its claims.
    public Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Validate that the supplied token is a User Service access token.
    public Claims validateAccessToken(String token) {

        Claims claims = extractAllClaims(token);

        String tokenType =
                claims.get("type", String.class);

        String email = claims.getSubject();

        String tokenId = claims.getId();

        String role =
                claims.get("role", String.class);

        if (!"ACCESS".equals(tokenType)) {
            throw new IllegalArgumentException(
                    "Only access tokens are accepted"
            );
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "JWT subject is missing"
            );
        }

        if (tokenId == null || tokenId.isBlank()) {
            throw new IllegalArgumentException(
                    "JWT token ID is missing"
            );
        }

        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException(
                    "JWT role is missing"
            );
        }

        return claims;
    }
}