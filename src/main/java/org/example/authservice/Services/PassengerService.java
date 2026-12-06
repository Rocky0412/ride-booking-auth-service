
package org.example.authservice.Services;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.authservice.DTOS.LoginDTO;
import org.example.authservice.DTOS.LoginResponseDTO;
import org.example.authservice.DTOS.Passengers.PassengerLoginDTO;
import org.example.authservice.Entity.PassengerAuth;
import org.example.authservice.Repositories.PassengerAuthRepository;
import org.example.authservice.Services.JwtUtilities.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PassengerService {

    // Repository: Used to communicate with the database
    // and perform CRUD operations on PassengerAuth.
    private PassengerAuthRepository passengerAuthRepository;

    // PasswordEncoder: Used to hash passwords during registration
    // and verify passwords during login.
    private PasswordEncoder passwordEncoder;

    // JwtService: Responsible for generating and validating JWT tokens.
    private JwtService jwtService;

    // Constructor Injection:
    // Spring automatically injects the required beans.
    @Autowired
    public PassengerService(
            PassengerAuthRepository passengerAuthRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.passengerAuthRepository = passengerAuthRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // =====================================================
    // 1. PASSENGER REGISTRATION
    // =====================================================

    public PassengerAuth registerPassenger(
            PassengerLoginDTO passengerDTO) {

        // Check whether a passenger with this email
        // already exists in the database.
        if (passengerAuthRepository.existsByEmail(
                passengerDTO.getEmail())) {

            throw new IllegalArgumentException(
                    "Email already exists");
        }

        // Create a new PassengerAuth entity.
        PassengerAuth passengerAuth = PassengerAuth
                .builder()

                // Store passenger email.
                .email(passengerDTO.getEmail())

                // NEVER store plain-text passwords.
                // BCrypt converts the password into a secure hash.
                .password(passwordEncoder.encode(
                        passengerDTO.getPassword()))

                .build();

        // Save passenger details into the database.
        return passengerAuthRepository.save(passengerAuth);
    }


    // =====================================================
    // 2. PASSENGER LOGIN
    // =====================================================

    public LoginResponseDTO loginPassenger(
            LoginDTO loginDTO, HttpServletRequest request, HttpServletResponse response) throws Exception {

        // STEP 1: CHECK WHETHER PASSENGER EXISTS

        // Check whether the submitted email exists
        // in the passenger authentication table.
        if (!passengerAuthRepository.existsByEmail(
                loginDTO.getEmail())) {

            throw new IllegalArgumentException(
                    "Email does not exist");
        }

        // STEP 2: FETCH PASSENGER FROM DATABASE

        // Retrieve the complete passenger record
        // using the email provided during login.
        Optional<PassengerAuth> passengerAuth =
                passengerAuthRepository.findByEmail(
                        loginDTO.getEmail());

        PassengerAuth passenger = passengerAuth.get();


        // STEP 3: VERIFY PASSWORD

        // Compare:
        // 1. Raw password entered by the passenger.
        // 2. BCrypt hashed password stored in the database.
        //
        // matches() performs the comparison without
        // decrypting the stored password.
        if (!passwordEncoder.matches(
                loginDTO.getPassword(),
                passenger.getPassword())) {

            throw new IllegalArgumentException(
                    "Password does not match");
        }


        // STEP 4: PREPARE JWT CLAIMS

        // Claims represent additional information
        // stored inside the JWT payload.
        Map<String, Object> claims = new HashMap<>();

        // Store passenger email as additional information.
        claims.put("email", passenger.getEmail());

        // Store passenger role.
        claims.put("role", passenger.getRole());


        // STEP 5: CREATE USERDETAILS OBJECT

        // UserDetails represents the authenticated user's
        // information required by Spring Security.
        //
        // Here, we use email as the username.
        UserDetails userDetails = User
                .withUsername(loginDTO.getEmail())
                .password(passenger.getPassword())
                .authorities("ROLE_PASSENGER")
                .build();


        // STEP 6: GENERATE JWT TOKEN

        // JwtService generates a digitally signed JWT.
        //
        // Parameters:
        // userDetails -> Contains the passenger username.
        // claims      -> Additional JWT payload information.
        // PASSENGER   -> Identifies the user type.
        String jwtToken = jwtService.generateToken(
                userDetails,
                claims,
                "PASSENGER"
        );


        // STEP 7: CREATE HTTP COOKIE

        // ResponseCookie creates an HTTP cookie
        // containing the generated JWT.
        ResponseCookie responseCookie =
                ResponseCookie.from("jwt-token", jwtToken)

                        // Prevent JavaScript from reading the cookie
                        .httpOnly(true)

                        // false for local HTTP development
                        .secure(false)

                        // Available across all application paths
                        .path("/")

                        // Expires after one hour
                        .maxAge(60 * 60)

                        // Helps mitigate certain CSRF attacks
                        .sameSite("Lax")

                        .build();

// Add cookie to HTTP response header
        response.addHeader(
                HttpHeaders.SET_COOKIE,
                responseCookie.toString()
        );
        // STEP 8: RETURN LOGIN RESPONSE

        // IMPORTANT:
        // Creating ResponseCookie does not automatically
        // send it to the browser.
        //
        // The Controller must attach this cookie
        // to the HTTP response using the Set-Cookie header.

        return LoginResponseDTO
                .builder()

                // Return JWT in response DTO.
                .token(jwtToken)

                // Login success message.
                .message("Successfully logged in")

                .build();
    }
}

