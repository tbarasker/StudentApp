package com.student.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Authorize HTTP requests
            .authorizeHttpRequests(authorize -> authorize
                // Allow unrestricted access to health and info endpoints
                .antMatchers("/actuator/health", "/actuator/info").permitAll()
                // Restrict other actuator endpoints to ADMIN role
                .antMatchers("/actuator/**").hasRole("ADMIN")
                // Restrict all other requests to authenticated users
                .anyRequest().authenticated()
            )
            // Enable HTTP Basic authentication
            .httpBasic()
            .and()
            // Disable CSRF (use caution in production for stateful applications)
            .csrf().disable();

        return http.build();
    }
}




