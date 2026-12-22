package org.tradePulse.cartService;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String AUTHORIZATION = "Authorization";
    private static final String BEARER = "Bearer ";

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String header = request.getHeader(AUTHORIZATION);

        if (header == null || !header.startsWith(BEARER)) {

            filterChain.doFilter(request, response);

            return;

        }

        try {

            String token = header.substring(BEARER.length());

            if (!jwtService.isTokenValid(token)) {

                filterChain.doFilter(request, response);

                return;

            }

            String username = jwtService.extractUsername(token);

            String role = jwtService.extractRole(token);

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(

                            username,

                            null,

                            List.of(
                                    new SimpleGrantedAuthority(
                                            role.startsWith("ROLE_") ? role : "ROLE_" + role
                                    )
                            )

                    );

            authentication.setDetails(

                    new WebAuthenticationDetailsSource()
                            .buildDetails(request)

            );

            SecurityContextHolder
                    .getContext()
                    .setAuthentication(authentication);

        } catch (JwtException ex) {

            log.warn("Invalid JWT: {}", ex.getMessage());

            SecurityContextHolder.clearContext();

        }

        filterChain.doFilter(request, response);

    }

}
