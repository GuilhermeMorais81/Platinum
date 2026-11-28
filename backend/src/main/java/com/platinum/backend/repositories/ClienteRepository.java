package com.platinum.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.platinum.backend.data.projections.LogInProjection;
import com.platinum.backend.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE cpf = :cpf)", nativeQuery = true)
    public boolean isCPFrepeated(String cpf);
    
    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE email = :email)", nativeQuery = true)
    public boolean isEmailrepeated(String email);

    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE phone_number = :phoneNumber)", nativeQuery = true)
    public boolean isPhoneNumberRepeated(String phoneNumber);

    @Query(value = "SELECT id AS id, name AS name, password_hash AS passwordHash FROM cliente where email = :email", nativeQuery = true)
    public Optional<LogInProjection> getByEmail(String email);
}
