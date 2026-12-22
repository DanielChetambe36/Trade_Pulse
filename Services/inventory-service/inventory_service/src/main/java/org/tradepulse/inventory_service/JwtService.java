
package org.tradepulse.inventory_service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    private SecretKey signingKey;

    @PostConstruct
    public void init() {

        // IMPORTANT: Match User Service Base64 decoding.
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);

        if (keyBytes.length < 32) {
            throw new IllegalStateException(
                    "JWT secret must decode to at least 32 bytes"
            );
        }

        signingKey = Keys.hmacShaKeyFor(keyBytes);
    }

    // Verify signature and extract JWT claims.
    public Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Validate User Service access token.
    public Claims validateAccessToken(String token) {

        Claims claims = extractAllClaims(token);

        String tokenType =
                claims.get("type", String.class);

        String email = claims.getSubject();

        String tokenId = claims.getId();

        String role =
                claims.get("role", String.class);

        String userId =
                claims.get("userId", String.class);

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

        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException(
                    "JWT user ID is missing"
            );
        }

        return claims;
    }

    public String extractEmail(String token) {
        return validateAccessToken(token).getSubject();
    }

    public String extractRole(String token) {
        return validateAccessToken(token)
                .get("role", String.class);
    }

    public String extractUserId(String token) {
        return validateAccessToken(token)
                .get("userId", String.class);
    }

    public String extractTokenId(String token) {
        return validateAccessToken(token).getId();
    }
}
