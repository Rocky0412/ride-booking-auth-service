
package org.example.authservice.Security.Filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.authservice.Security.CustomUserDetailsService.DriverUserDetailService;
import org.example.authservice.Security.CustomUserDetailsService.PassengerUserDetailsServices;
import org.example.authservice.Services.JwtUtilities.JwtService;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final PassengerUserDetailsServices passengerUserDetailsServices;

    private final DriverUserDetailService driverUserDetailService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            PassengerUserDetailsServices passengerUserDetailsServices,
            DriverUserDetailService driverUserDetailService) {

        this.jwtService = jwtService;
        this.passengerUserDetailsServices = passengerUserDetailsServices;
        this.driverUserDetailService = driverUserDetailService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println("===== JWT FILTER STARTED =====");

        // STEP 1: Extract JWT from cookie.

        String token = null;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {

            for (Cookie cookie : cookies) {

                if ("jwt-token".equals(cookie.getName())) {

                    token = cookie.getValue();
                    break;
                }
            }
        }

        // STEP 2: If token is missing, continue without authentication.

        if (token == null || token.isBlank()) {

            System.out.println("JWT TOKEN NOT FOUND");

            filterChain.doFilter(request, response);
            return;
        }

        try {

            System.out.println("JWT TOKEN FOUND");

            // STEP 3: Extract username (JWT subject).

            String username = jwtService.getPayloadFromToken(
                    token,
                    claims -> claims.getSubject()
            );

            System.out.println("USERNAME: " + username);

            // STEP 4: Extract role.

            String role = jwtService.getPayloadFromToken(
                    token,
                    claims -> claims.get("role", String.class)
            );

            System.out.println("JWT ROLE: " + role);

            // STEP 5: Load correct user based on JWT role.

            UserDetails userDetails;

            if ("PASSENGER".equalsIgnoreCase(role)
                    || "ROLE_PASSENGER".equalsIgnoreCase(role)) {

                userDetails = passengerUserDetailsServices
                        .loadUserByUsername(username);

            } else if ("DRIVER".equalsIgnoreCase(role)
                    || "ROLE_DRIVER".equalsIgnoreCase(role)) {

                userDetails = driverUserDetailService
                        .loadUserByUsername(username);

            } else {

                System.out.println("INVALID USER ROLE");

                SecurityContextHolder.clearContext();

                filterChain.doFilter(request, response);
                return;
            }

            // STEP 6: Validate JWT.

            if (jwtService.isValidateToken(token, userDetails)) {

                // STEP 7: Create Authentication object.

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                // STEP 8: Store Authentication in SecurityContext.

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);

                System.out.println("JWT AUTHENTICATION SUCCESSFUL");

                System.out.println(
                        "AUTHORITIES: " + userDetails.getAuthorities()
                );

            } else {

                System.out.println("JWT VALIDATION FAILED");

                SecurityContextHolder.clearContext();
            }

        } catch (Exception exception) {

            System.out.println("JWT AUTHENTICATION ERROR: "
                    + exception.getMessage());

            SecurityContextHolder.clearContext();
        }

        // STEP 9: Continue filter chain.

        filterChain.doFilter(request, response);
    }
}
