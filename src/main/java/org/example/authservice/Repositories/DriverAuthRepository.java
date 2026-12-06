package org.example.authservice.Repositories;

import org.example.authservice.Entity.DriverAuth;
import org.example.authservice.Entity.PassengerAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DriverAuthRepository extends JpaRepository<DriverAuth, UUID> {
    public Optional<DriverAuth> findByEmail(String email);
    public Boolean existsByEmail(String email);
}
