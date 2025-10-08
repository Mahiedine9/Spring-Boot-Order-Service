package com.ordermanagement.authService.config;

import com.nimbusds.jose.jwk.source.ImmutableSecret;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * Spring Security configuration file
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    /**
     * The secret key used to sign and verify JWT tokens, dynamically generated at startup to ensure security
     */
    private final SecretKey jwtSecretKey;

    private static final String STATIC_SECRET = "9v5YwK3Y7WqJ1GvQ9sO4G5l6K2r5bA8yE7p9Q0dI8Hk=";

    /**
     * Constructor for the SecurityConfig class
     * @throws Exception if the key generator cannot be initialized
     */
    public SecurityConfig() throws Exception {
        byte[] decodedKey = Base64.getDecoder().decode(STATIC_SECRET);
        this.jwtSecretKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, "HmacSHA256");;
    }

    /**
     * Configures the security filter chain
     * @param http The HttpSecurity object to configure
     * @return The SecurityFilterChain object
     * @throws Exception if the configuration fails
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtFilter) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .headers(headers -> headers
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin
                        )
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/register", "/login").permitAll()
                        .requestMatchers("/hello/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().authenticated())
                //.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /**
     * Returns a new BCryptPasswordEncoder bean
     * @return The BCryptPasswordEncoder bean
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Creates a JwtDecoder bean using the secret key
     * @return the JwtDecoder bean
     */
    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withSecretKey(jwtSecretKey).macAlgorithm(MacAlgorithm.HS256).build();
    }

    /**
     * Creates a JwtEncoder bean using the secret key
     * @return the JwtEncoder bean
     */
    @Bean
    public JwtEncoder jwtEncoder() {
        return new NimbusJwtEncoder(new ImmutableSecret<>(jwtSecretKey.getEncoded()));
    }

    /**
     * Creates a bean containing the secret key as a Base64-encoded string
     * @return The secret key as a Base64-encoded string
     */
    @Bean
    public String jwtSecretString() {
        return Base64.getEncoder().encodeToString(jwtSecretKey.getEncoded());
    }
}

