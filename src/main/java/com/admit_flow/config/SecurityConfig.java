package com.admit_flow.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.POST, "/api/applications").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/applications/*/documents").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/applications/*/documents").permitAll()
                .anyRequest().authenticated()
            );
        http.httpBasic(org.springframework.security.config.Customizer.withDefaults());
        return http.build();
        
    }
}