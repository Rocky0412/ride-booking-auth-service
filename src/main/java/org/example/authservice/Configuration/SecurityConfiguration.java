
package org.example.authservice.Configuration;

import org.example.authservice.Security.CustomUserDetailsService.DriverUserDetailService;
import org.example.authservice.Security.CustomUserDetailsService.PassengerUserDetailsServices;
import org.example.authservice.Security.Filters.JwtAuthenticationFilter;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    // 1. PASSWORD ENCODER
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. PASSENGER AUTHENTICATION PROVIDER
    @Bean
    public AuthenticationProvider passengerAuthenticationProvider(
            PassengerUserDetailsServices passengerUserDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(passengerUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    // 3. DRIVER AUTHENTICATION PROVIDER
    @Bean
    public AuthenticationProvider driverAuthenticationProvider(
            DriverUserDetailService driverUserDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(driverUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    // 4. AUTHENTICATION MANAGER
    @Bean
    public AuthenticationManager authenticationManager(
            @Qualifier("passengerAuthenticationProvider")
            AuthenticationProvider passengerProvider,

            @Qualifier("driverAuthenticationProvider")
            AuthenticationProvider driverProvider) {

        return new ProviderManager(
                List.of(passengerProvider, driverProvider)
        );
    }

    // 5. SECURITY FILTER CHAIN
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationManager authenticationManager,
            JwtAuthenticationFilter jwtAuthenticationFilter)
            throws Exception {

        http
                .authenticationManager(authenticationManager)

                // Configure CSRF protection appropriately
                // for your cookie-based JWT authentication.
                .csrf(csrf -> csrf.disable())

                // JWT authentication is stateless.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // Disable HTTP Basic.
                .httpBasic(basic -> basic.disable())

                // Authorization rules.
                .authorizeHttpRequests(auth -> auth

                        // Public authentication endpoints.
                        .requestMatchers("/api/v1/auth/**")
                        .permitAll()

                        // Passenger APIs.
                        .requestMatchers("/api/v1/passenger/**")
                        .hasRole("PASSENGER")

                        // Driver APIs.
                        .requestMatchers("/api/v1/driver/**")
                        .hasRole("DRIVER")

                        // All remaining endpoints require authentication.
                        .anyRequest()
                        .authenticated()
                )

                // Register JWT filter.
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
