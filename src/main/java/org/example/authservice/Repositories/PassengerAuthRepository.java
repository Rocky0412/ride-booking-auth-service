package org.example.authservice.Repositories;

import org.antlr.v4.runtime.atn.SemanticContext;
import org.example.authservice.Entity.PassengerAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface PassengerAuthRepository extends JpaRepository<PassengerAuth, UUID> {

    public Boolean existsByEmail(String email);
    public Optional<PassengerAuth> findByEmail(String email);
}
