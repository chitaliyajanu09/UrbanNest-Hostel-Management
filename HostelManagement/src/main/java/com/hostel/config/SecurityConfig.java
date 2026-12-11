package com.hostel.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ==========================
    // PASSWORD ENCODER
    // ==========================

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ==========================
    // SECURITY CONFIGURATION
    // ==========================

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http

            // Disable CSRF
            .csrf(csrf -> csrf.disable())

            // Authorization
            .authorizeHttpRequests(auth -> auth

                // Home page
                .requestMatchers("/").permitAll()

                // Login and Register
                .requestMatchers(
                    "/api/auth/login",
                    "/api/auth/register"
                ).permitAll()

                // All Student and Parent routes
                // Dashboard, Library, Fees, Mess,
                // Laundry, Leave and Parent Login
                .requestMatchers("/api/auth/**").permitAll()

                // All Admin routes
                .requestMatchers("/api/admin/**").permitAll()

                // CSS, JavaScript and Images
                .requestMatchers(
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/webjars/**"
                ).permitAll()

                // Other application routes
                .anyRequest().permitAll()
            );

        return http.build();
    }
}