package org.example.authservice.Controllers;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.authservice.DTOS.Drivers.DriverLoginDTO;
import org.example.authservice.DTOS.LoginDTO;
import org.example.authservice.Repositories.DriverAuthRepository;
import org.example.authservice.Services.DriverService;
import org.example.authservice.Services.JwtUtilities.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth/driver")
public class DriverAuthenticationController {


    private final DriverService driverService;
    private JwtService jwtService;

    @Autowired
    public DriverAuthenticationController(DriverService driverService, JwtService jwtService) {
        this.driverService = driverService;
        this.jwtService = jwtService;
    }

    @PostMapping("/registration")
    public ResponseEntity<?> driverRegistration(@RequestBody DriverLoginDTO driverLoginDTO, HttpServletRequest request, HttpServletResponse response) throws Exception{

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(driverService.registerDriver(driverLoginDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<?> driverLogin(@RequestBody DriverLoginDTO driverLoginDTO,
                                         HttpServletRequest request,
                                         HttpServletResponse response) throws Exception{


        //checked the email exit of not
        return null;
    }





}
