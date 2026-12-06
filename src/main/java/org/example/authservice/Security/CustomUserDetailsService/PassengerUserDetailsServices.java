package org.example.authservice.Security.CustomUserDetailsService;

import org.example.authservice.Entity.PassengerAuth;
import org.example.authservice.Repositories.PassengerAuthRepository;
import org.example.authservice.Security.CustomUserDetails.PassengerUserDetails;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class PassengerUserDetailsServices implements UserDetailsService {

    private final PassengerAuthRepository passengerAuthRepository;
    @Autowired
    PassengerUserDetailsServices(PassengerAuthRepository passengerAuthRepository, PasswordEncoder passwordEncoder) {
        this.passengerAuthRepository = passengerAuthRepository;
    }
    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {

        PassengerAuth passengerAuth= passengerAuthRepository.findByEmail(username).orElseThrow(
                ()-> new UsernameNotFoundException(username)
        );

        return new PassengerUserDetails(passengerAuth);
    }
}
