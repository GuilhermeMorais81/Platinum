package com.platinum.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.platinum.backend.data.projections.LogInProjection;
import com.platinum.backend.models.Cliente;

import jakarta.transaction.Transactional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE cpf = :cpf)", nativeQuery = true)
    public boolean isCPFrepeated(String cpf);
    
    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE email = :email)", nativeQuery = true)
    public boolean isEmailRegistered(String email);

    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE phone_number = :phoneNumber)", nativeQuery = true)
    public boolean isPhoneNumberRepeated(String phoneNumber);

    @Query(value = "SELECT id AS id, name AS name, password_hash AS passwordHash FROM cliente where email = :email", nativeQuery = true)
    public Optional<LogInProjection> getByEmail(String email);

    @Transactional 
    @Modifying 
    @Query(value = "UPDATE cliente SET password_hash = :passwordHash WHERE id = :id", nativeQuery = true)
    public int updatePassword(int id, String passwordHash);
}
