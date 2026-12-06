package org.example.authservice.Security.CustomUserDetails;

import org.example.authservice.Entity.PassengerAuth;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;




public class PassengerUserDetails implements UserDetails {


    private PassengerAuth passengerAuth;

    public PassengerUserDetails(PassengerAuth passengerAuth) {
        this.passengerAuth = passengerAuth;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return List.of(
                new SimpleGrantedAuthority("ROLE_PASSENGER")
        );
    }
    @Override
    public @Nullable String getPassword() {
        return passengerAuth.getPassword();
    }

    @Override
    public String getUsername() {
        return passengerAuth.getEmail();
    }
}
