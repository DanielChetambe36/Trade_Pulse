package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain( HttpSecurity http ) throws Exception {
        http
                /* Disable CSRF */
                .csrf( csrf -> csrf.disable() )
                /* CORS */
                .cors( cors -> cors.configurationSource(
                                request -> { CorsConfiguration configuration = new CorsConfiguration();
                                    configuration.setAllowedOrigins( List.of("http://localhost:5173" ) );
                                    configuration.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS") );
                                    configuration.setAllowedHeaders( List.of("*" ) );
                                    configuration.setAllowCredentials( true );
                                    return configuration;
                                }
                        )
                )
                /* Stateless Authentication */
                .sessionManagement( session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                /* Public Endpoints */
                .authorizeHttpRequests(
                        auth -> auth.requestMatchers("/api/auth/**" ).permitAll().requestMatchers("/actuator/health" )
                                .permitAll().requestMatchers("/swagger-ui/**","/v3/api-docs/**")
                                .permitAll()
                                /* Protected User Endpoints */
                                .requestMatchers("/api/auth/**")
                                .authenticated()
                                /* Everything Else */
                                .anyRequest()
                                .authenticated()
                )
                /* Add JWT Filter */
                .addFilterBefore( jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
