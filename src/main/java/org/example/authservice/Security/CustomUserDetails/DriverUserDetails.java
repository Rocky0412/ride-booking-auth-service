package org.example.authservice.Security.CustomUserDetails;

import jakarta.persistence.Column;
import org.example.authservice.Entity.DriverAuth;
import org.example.authservice.Entity.PassengerAuth;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;

public class DriverUserDetails implements UserDetails {

    DriverAuth driverAuth;
    public DriverUserDetails(DriverAuth driverAuth) {
        this.driverAuth = driverAuth;
    }

    @Override
    public @Nullable String getPassword() {
        return  driverAuth.getPassword();
    }

    @Override
    public String getUsername() {
        return driverAuth.getEmail();
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return List.of(
                new SimpleGrantedAuthority("ROLE_PASSENGER")
        );
    }
}
