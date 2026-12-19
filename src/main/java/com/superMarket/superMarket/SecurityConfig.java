package com.superMarket.superMarket;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PathRequest.toH2Console()).permitAll()
                        .requestMatchers(
                                "/products", "/products/**",
                                "/categories", "/categories/**"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(
                                PathRequest.toH2Console(),
                                org.springframework.security.web.util.matcher
                                        .AntPathRequestMatcher.antMatcher("/products/**"),
                                org.springframework.security.web.util.matcher
                                        .AntPathRequestMatcher.antMatcher("/categories/**")
                        )
                )
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin())
                );
        System.out.println("Security configuration applied.");

        return http.build();
    }
}