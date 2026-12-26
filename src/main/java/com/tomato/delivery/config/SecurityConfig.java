package com.tomato.delivery.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/docs", "/docs/**", "/swagger-ui/**", "/v3/api-docs/**", "/actuator/health",
                    "/api/eval/**", "/api/payments/webhook").permitAll()
                .anyRequest().permitAll())
            .build();
    }
}
