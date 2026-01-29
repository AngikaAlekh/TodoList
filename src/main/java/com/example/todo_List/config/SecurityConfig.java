package com.example.todo_List.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Disable CSRF for local development (otherwise POST requests will fail)
            .csrf(csrf -> csrf.disable())
            
            // 2. Define which paths are public and which are private
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/**").permitAll() // Public: Register & Login
                .anyRequest().authenticated()               // Private: All ToDo APIs
            )
            
            // 3. Use Basic Auth (No tokens needed, uses username/password in headers)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}

