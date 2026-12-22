package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                // REST API uses JWT Bearer authentication.
                .csrf(csrf -> csrf.disable())

                // Enable configured CORS.
                .cors(Customizer.withDefaults())

                // No HTTP sessions.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())

                // Authorization rules.
                .authorizeHttpRequests(auth -> auth

                        // Swagger documentation.
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()

                        // CORS preflight requests.
                        .requestMatchers(HttpMethod.OPTIONS, "/**")
                        .permitAll()

                        // =====================================
                        // INVENTORY READ OPERATIONS
                        // =====================================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/inventory",
                                "/inventory/{inventoryId}",
                                "/inventory/product/{productId}",
                                "/inventory/shop/{shopId}"
                        )
                        .hasAnyRole(
                                "CUSTOMER",
                                "SHOP_OWNER",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Low-stock reports.
                        .requestMatchers(
                                HttpMethod.GET,
                                "/inventory/low-stock"
                        )
                        .hasAnyRole(
                                "SHOP_OWNER",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // =====================================
                        // INVENTORY CRUD
                        // =====================================

                        // Create inventory.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/inventory"
                        )
                        .hasAnyRole(
                                "SHOP_OWNER",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Update inventory.
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/inventory/*"
                        )
                        .hasAnyRole(
                                "SHOP_OWNER",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Delete inventory.
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/inventory/*"
                        )
                        .hasAnyRole(
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // =====================================
                        // STOCK OPERATIONS
                        // =====================================

                        // Increase stock.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/inventory/*/increase"
                        )
                        .hasAnyRole(
                                "SHOP_OWNER",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Decrease stock.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/inventory/*/decrease"
                        )
                        .hasAnyRole(
                                "SHOP_OWNER",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Reserve stock.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/inventory/*/reserve"
                        )
                        .hasAnyRole(
                                "ORDER_SERVICE",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Release reserved stock.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/inventory/*/release"
                        )
                        .hasAnyRole(
                                "ORDER_SERVICE",
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Manual stock adjustment.
                        .requestMatchers(
                                HttpMethod.POST,
                                "/inventory/*/adjust"
                        )
                        .hasAnyRole(
                                "INVENTORY_MANAGER",
                                "ADMIN"
                        )

                        // Everything else requires authentication.
                        .anyRequest()
                        .authenticated()
                )

                // JWT authentication filter.
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}