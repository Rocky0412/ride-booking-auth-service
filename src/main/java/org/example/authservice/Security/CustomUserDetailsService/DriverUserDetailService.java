package org.example.authservice.Security.CustomUserDetailsService;

import org.example.authservice.Entity.DriverAuth;
import org.example.authservice.Repositories.DriverAuthRepository;
import org.example.authservice.Security.CustomUserDetails.DriverUserDetails;
import org.example.authservice.Security.CustomUserDetails.PassengerUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class DriverUserDetailService implements UserDetailsService {

    private final DriverAuthRepository driverAuthRepository;
    @Autowired
    DriverUserDetailService(DriverAuthRepository driverAuthRepository) {
        this.driverAuthRepository = driverAuthRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        DriverAuth driverAuth = driverAuthRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        return new DriverUserDetails(driverAuth);
    }
}
