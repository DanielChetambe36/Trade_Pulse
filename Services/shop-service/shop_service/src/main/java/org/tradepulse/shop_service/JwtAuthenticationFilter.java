package org.tradepulse.shop_service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import feign.FeignException;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final UserServiceClient userServiceClient;

    @Value("${internal.service-key}")
    private String internalServiceKey;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        String authHeader =
                request.getHeader("Authorization");

        // No Bearer token: let Spring Security handle the request.
        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            // 1. Validate signature, expiry and ACCESS token type.
            Claims claims =
                    jwtService.validateAccessToken(token);

            // 2. Extract the token ID.
            String tokenId = claims.getId();

            // 3. Ask User Service whether this token was revoked.
            TokenStatusResponse status =
                    userServiceClient.checkTokenStatus(
                            new TokenStatusRequest(tokenId),
                            internalServiceKey
                    );

            if (status == null) {
                response.sendError(
                        HttpServletResponse.SC_SERVICE_UNAVAILABLE,
                        "Unable to verify token status"
                );
                return;
            }

            if (status.revoked()) {
                response.sendError(
                        HttpServletResponse.SC_UNAUTHORIZED,
                        "Access token has been revoked"
                );
                return;
            }

            // 4. Extract the authenticated user's identity.
            String email = claims.getSubject();

            String role =
                    claims.get("role", String.class);

            // 5. Create Spring Security authority.
            List<SimpleGrantedAuthority> authorities =
                    List.of(
                            new SimpleGrantedAuthority(
                                    "ROLE_" + role
                            )
                    );

            // 6. Create authentication using the user's email.
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            email,
                            null,
                            authorities
                    );

            authentication.setDetails(
                    new WebAuthenticationDetailsSource()
                            .buildDetails(request)
            );

            // 7. Store authentication in Spring Security.
            SecurityContextHolder.getContext()
                    .setAuthentication(authentication);

        } catch (FeignException ex) {

            // User Service could not be reached or returned an error.
            SecurityContextHolder.clearContext();

            response.sendError(
                    HttpStatus.SERVICE_UNAVAILABLE.value(),
                    "User Service token validation is unavailable"
            );
            return;

        } catch (JwtException |
                 IllegalArgumentException ex) {

            // Invalid signature, expired token, or invalid claims.
            SecurityContextHolder.clearContext();

            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid or expired access token"
            );
            return;
        }

        filterChain.doFilter(request, response);
    }
}