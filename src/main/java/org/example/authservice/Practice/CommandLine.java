package org.example.authservice.Practice;

import lombok.AllArgsConstructor;
import org.example.authservice.Security.CustomUserDetails.PassengerUserDetails;
import org.example.authservice.Services.JwtUtilities.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.config.authentication.PasswordEncoderParser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


@Component
public class CommandLine implements CommandLineRunner {

    private final JwtService jwtService;

    @Autowired
    PasswordEncoder passwordEncoder;
    @Value("${rocky.password}")
    String password ;
    @Autowired
    public CommandLine(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public void run(String... args) throws Exception {

//        System.out.println("Password: "+password);
//        String encodedPassword = passwordEncoder.encode(password);
//        System.out.println("Encoded Password: " + encodedPassword);
//
//        Boolean check = passwordEncoder.matches(password + "R",encodedPassword);
//
//        System.out.println("Check Password: "+check);
//
//        UserDetails user = User.withUsername("user")
//                .password(password)
//                .roles("USER")
//                .build();
//
//
//        //
//
//        System.out.println("\n================================");
//        System.out.println("       JWT TESTING STARTED");
//        System.out.println("================================");
//
//
//
//// STEP 1: Create dummy Passenger UserDetails
//        UserDetails passengerUserDetails =
//                User.builder()
//                        .username("rocky@gmail.com")
//                        .password("password123")
//                        .roles("PASSENGER")
//                        .build();
//
//// STEP 2: Create custom payload claims
//        Map<String, Object> claims = new HashMap<>();
//
//        claims.put("userId", 101L);
//        claims.put("city", "Pune");
//        claims.put("accountType", "PASSENGER");
//        claims.put("role", "PASSENGER");
//
//// STEP 3: Generate JWT
//        String token = jwtService.generateToken(
//                passengerUserDetails,
//                claims,
//                "Passenger"
//        );
//
//        System.out.println("\n1. GENERATED JWT:");
//        System.out.println(token);

    }
}
