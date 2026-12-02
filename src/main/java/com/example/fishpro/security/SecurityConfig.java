package com.example.fishpro.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    // =========================
    // PASSWORD ENCODER
    // =========================
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // =========================
    // AUTHENTICATION MANAGER
    // =========================
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration
    ) throws Exception {
        return configuration.getAuthenticationManager();
    }

    // =========================
    // SECURITY FILTER CHAIN
    // =========================
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                // Disable CSRF because we are using JWT
                .csrf(csrf -> csrf.disable())

                // Enable CORS
                .cors(cors -> {})

                // Stateless authentication
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // =========================
                // AUTHORIZATION RULES
                // =========================
                .authorizeHttpRequests(auth -> auth

                        // -------------------------
                        // PUBLIC AUTHENTICATION
                        // -------------------------
                        .requestMatchers(
                                "/api/auth/**"
                        ).permitAll()

                        // -------------------------
                        // PRACTICALS
                        // -------------------------
                        // Lecturers can create/update/delete
                        // Students can view practicals
                        .requestMatchers(
                                org.springframework.http.HttpMethod.GET,
                                "/api/practicals/**"
                        ).hasAnyRole(
                                "LECTURER",
                                "STUDENT",
                                "ADMIN"
                        )

                        .requestMatchers(
                                org.springframework.http.HttpMethod.POST,
                                "/api/practicals/**"
                        ).hasAnyRole(
                                "LECTURER",
                                "ADMIN"
                        )

                        .requestMatchers(
                                org.springframework.http.HttpMethod.PUT,
                                "/api/practicals/**"
                        ).hasAnyRole(
                                "LECTURER",
                                "ADMIN"
                        )

                        .requestMatchers(
                                org.springframework.http.HttpMethod.DELETE,
                                "/api/practicals/**"
                        ).hasAnyRole(
                                "LECTURER",
                                "ADMIN"
                        )

                        // -------------------------
                        // ADMIN
                        // -------------------------
                        .requestMatchers(
                                "/api/admin/**"
                        ).hasRole("ADMIN")

                        // -------------------------
                        // LECTURER
                        // -------------------------
                        .requestMatchers(
                                "/api/lecturer/**"
                        ).hasAnyRole(
                                "LECTURER",
                                "ADMIN"
                        )

                        // -------------------------
                        // STUDENT
                        // -------------------------
                        .requestMatchers(
                                "/api/student/**"
                        ).hasAnyRole(
                                "STUDENT",
                                "ADMIN"
                        )

                        // -------------------------
                        // EVERYTHING ELSE
                        // -------------------------
                        .anyRequest().authenticated()
                )

                // JWT authentication filter
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
