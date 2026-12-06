package org.example.authservice.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/passenger")
public class PassengerController {

    @GetMapping("/me")
    public ResponseEntity<?> getPassengerDetails(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                Map.of(
                        "message", "Passenger authenticated successfully",
                        "email", email
                )
        );
    }
}