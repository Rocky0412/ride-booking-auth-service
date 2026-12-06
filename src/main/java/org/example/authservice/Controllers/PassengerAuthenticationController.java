package org.example.authservice.Controllers;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.authservice.DTOS.LoginDTO;
import org.example.authservice.DTOS.LoginResponseDTO;
import org.example.authservice.DTOS.Passengers.PassengerLoginDTO;
import org.example.authservice.Entity.PassengerAuth;
import org.example.authservice.Repositories.PassengerAuthRepository;
import org.example.authservice.Services.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/auth/passenger")
public class PassengerAuthenticationController {



   private PassengerService passengerService;

    @Autowired
    PassengerAuthenticationController(PassengerService passengerService) {
        this.passengerService = passengerService;
    };



    @PostMapping("/registration")
    ResponseEntity<?> passengerRegistration(@RequestBody PassengerLoginDTO passengerDTO)
    {


        return ResponseEntity.status(HttpStatus.CREATED).body(passengerService.registerPassenger(passengerDTO));
    }

    @PostMapping("/login")
    ResponseEntity<LoginResponseDTO> passengerLogin(@RequestBody LoginDTO loginDTO, HttpServletRequest request
    , HttpServletResponse response) throws Exception {
        return ResponseEntity.ok(passengerService.loginPassenger(loginDTO,request,response));
    }

    @PostMapping("/logout")
    ResponseEntity<?> passengerLogout()
    {
        return ResponseEntity.ok("Logout successful");
    }
    
}
