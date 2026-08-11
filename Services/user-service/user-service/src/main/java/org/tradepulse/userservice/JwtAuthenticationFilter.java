package org.tradepulse.userservice;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain ) throws ServletException, IOException {
        /* Get Authorization Header */
        String authHeader = request.getHeader( "Authorization" );

        /* Check Bearer Token */
        if ( authHeader == null || !authHeader.startsWith( "Bearer " ) ) {
            filterChain.doFilter( request, response );
            return;
        }

        /* Extract Token */
        String jwt = authHeader.substring( 7 );

        /* Extract User Email */
        String email = jwtService.extractUsername( jwt );

        /* Authenticate User */
        if ( email != null && SecurityContextHolder.getContext().getAuthentication() == null ) {
            User user = userRepository.findByEmail( email ).orElse(null);

            if ( user != null && jwtService.isTokenValid( jwt, user ) ) {
                var authorities = List.of( new SimpleGrantedAuthority( "ROLE_" + user.getRole().name() ) );

                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        user, null, authorities );

                SecurityContextHolder.getContext().setAuthentication( authentication );
            }
        }

        /* Continue Request */
        filterChain.doFilter( request, response );
    }
}