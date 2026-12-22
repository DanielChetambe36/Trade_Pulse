package org.tradePulse.cartService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;
import java.util.function.Function;

@Service
@Slf4j
public class JwtService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    private SecretKey signingKey;

    @PostConstruct
    public void init() {

        this.signingKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(jwtSecret)
        );

    }

    /*
    |--------------------------------------------------------------------------
    | Extract Claims
    |--------------------------------------------------------------------------
    */

    public String extractUsername(String token) {

        return extractClaim(
                token,
                Claims::getSubject
        );

    }

    public UUID extractUserId(String token) {

        String value = extractClaim(
                token,
                claims -> claims.get("userId", String.class)
        );

        return value == null
                ? null
                : UUID.fromString(value);

    }

    public String extractEmail(String token) {

        return extractClaim(
                token,
                claims -> claims.get("email", String.class)
        );

    }

    public String extractRole(String token) {

        return extractClaim(
                token,
                claims -> claims.get("role", String.class)
        );

    }

    public Date extractExpiration(String token) {

        return extractClaim(
                token,
                Claims::getExpiration
        );

    }

    public <T> T extractClaim(
            String token,
            Function<Claims, T> resolver
    ) {

        Claims claims = extractAllClaims(token);

        return resolver.apply(claims);

    }

    /*
    |--------------------------------------------------------------------------
    | Validation
    |--------------------------------------------------------------------------
    */


    public boolean isTokenValid(String token) {

        try {
            Claims claims = extractAllClaims(token);

            String subject = claims.getSubject();
            String tokenType = claims.get("type", String.class);
            String role = claims.get("role", String.class);
            Date expiration = claims.getExpiration();

            return subject != null
                    && !subject.isBlank()
                    && "ACCESS".equals(tokenType)
                    && role != null
                    && !role.isBlank()
                    && expiration != null
                    && expiration.after(new Date());

        } catch (JwtException | IllegalArgumentException ex) {
            log.warn("JWT validation failed: {}", ex.getMessage());
            return false;
        }
    }


    public boolean isTokenExpired(String token) {

        return extractExpiration(token)
                .before(new Date());

    }

    /*
    |--------------------------------------------------------------------------
    | Internal
    |--------------------------------------------------------------------------
    */

    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

}
