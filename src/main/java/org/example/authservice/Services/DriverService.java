package org.example.authservice.Services;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.authservice.DTOS.Drivers.DriverLoginDTO;
import org.example.authservice.DTOS.LoginResponseDTO;
import org.example.authservice.Entity.DriverAuth;
import org.example.authservice.Repositories.DriverAuthRepository;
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
public class DriverService {

    private final DriverAuthRepository driverAuthRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    @Autowired
    DriverService(DriverAuthRepository driverAuthRepository, PasswordEncoder passwordEncoder, JwtService jwtService, JwtService jwtService1) {
        this.driverAuthRepository = driverAuthRepository;
        this.passwordEncoder = passwordEncoder;

        this.jwtService = jwtService1;
    }
    public DriverAuth registerDriver(DriverLoginDTO driverDTO) {

        if(driverAuthRepository.existsByEmail(driverDTO.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        DriverAuth driverAuth= DriverAuth
                .builder()
                .email(driverDTO.getEmail())
                .password(passwordEncoder.encode(driverDTO.getPassword()))
                .build();
        return driverAuthRepository.save(driverAuth);

    }

    public LoginResponseDTO loginDriver(DriverLoginDTO driverLoginDTO, HttpServletRequest request, HttpServletResponse response) throws Exception {

        if(!driverAuthRepository.existsByEmail(driverLoginDTO.getEmail())) {
            throw new IllegalArgumentException("Email not exists");
        }
        Optional<DriverAuth> driverAuth= driverAuthRepository.findByEmail(driverLoginDTO.getEmail());
        if(passwordEncoder.matches(driverLoginDTO.getPassword(),driverAuth.get().getPassword())) {
            throw new Exception("Wrong password");
        }
        UserDetails driver = User
                .builder()
                .username(driverLoginDTO.getEmail())
                .password(passwordEncoder.encode(driverLoginDTO.getPassword()))
                .authorities("ROLE_DRIVER")
                .build();
        Map<String,Object> claims = new HashMap<>();
        claims.put("role",driverAuth.get().getRole());
        claims.put("email",driverAuth.get().getEmail());

        String JwtToken= jwtService.generateToken(driver,claims,"DRIVER");

        System.out.println("JwtToken:"+JwtToken);
        ResponseCookie responseCookie=ResponseCookie.
                from("jwt-token",JwtToken)
                .httpOnly(false)
                .secure(false)
                .path("/")
                .maxAge(3600)
                .build();

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                responseCookie.toString()
        );


        return LoginResponseDTO
                .builder()
                .token(JwtToken)
                .message("Successfully logged in")
                .build();
    }
}
