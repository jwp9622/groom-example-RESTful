package com.example.restful.jwt.config;

import com.example.restful.jwt.JwtAuthenticationFilter;
import io.jsonwebtoken.Jwts;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig{
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http    .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests((auth) ->auth
                        .requestMatchers("/auth/**", "/", "/posts/**").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers(PathRequest.toH2Console()).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                //h2-console access
                .headers(headerConfig ->
                        headerConfig.frameOptions(frameOptionsConfig -> frameOptionsConfig.sameOrigin()))

                .formLogin(login -> login.disable());

        return http.build();
    }
}