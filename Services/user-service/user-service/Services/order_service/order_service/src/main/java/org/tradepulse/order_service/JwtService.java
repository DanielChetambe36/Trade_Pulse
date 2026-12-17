package org.tradepulse.order_service;

import io.jsonwebtoken.Claims;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public interface JwtService {

    Authentication authenticate(
            String token
    );

    @Service
    public class JwtServiceImpl
            implements JwtService {

        @Value("${jwt.secret}")
        private String secret;

        @Override
        public Authentication authenticate(
                String token
        ) {

            Claims claims =
                    Jwts.parser()
                            .verifyWith(getSigningKey())
                            .build()
                            .parseSignedClaims(token)
                            .getPayload();

            String email =
                    claims.getSubject();

            List<String> roles =
                    claims.get("roles", List.class);

            List<GrantedAuthority> authorities =
                    roles.stream()
                            .map(SimpleGrantedAuthority::new)
                            .toList();

            return new UsernamePasswordAuthenticationToken(
                    email,
                    null,
                    authorities
            );

        }

    }

}
