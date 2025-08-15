package com.example.productapp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class NoSecurityConfig {
  @Bean
  SecurityFilterChain filter(HttpSecurity http) throws Exception {
    http.csrf(csrf -> csrf.disable())
        .headers(h -> h.frameOptions(f -> f.disable()))
        .authorizeHttpRequests(a -> a.anyRequest().permitAll());
    return http.build();
  }
}
