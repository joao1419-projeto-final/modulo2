package com.example.modulo2login.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Desativa CSRF porque vamos usar JSON
            .csrf(csrf -> csrf.disable())
            
            // Configura autorização de endpoints
            .authorizeHttpRequests(auth -> auth
                // Libera endpoints do actuator
                .requestMatchers(
                    "/actuator/**"
                ).permitAll()
                
                // Libera endpoint de login
                .requestMatchers("/login").permitAll()
                
                // Demais endpoints exigem autenticação (se quiser usar JWT depois)
                .anyRequest().authenticated()
            )
            
            // Desabilita formLogin e httpBasic
            .httpBasic(httpBasic -> httpBasic.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
