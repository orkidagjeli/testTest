package com.facilization.conference_demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // PUBLIC ENDPOINTS
                        .requestMatchers(
                                "/api/auth/register",
                                "/login.html",
                                "/register.html",
                                "/dashbord.html",
                                "/",
                                "/index.html",
                                "/css/**",
                                "/js/**",
                                "/h2-console/**"
                        ).permitAll()

                        // EVERYTHING ELSE NEEDS LOGIN
                        .anyRequest().authenticated()
                )
                .httpBasic(httpBasic -> {}); //  BASIC AUTH ENABLED

        // allow H2 console
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}