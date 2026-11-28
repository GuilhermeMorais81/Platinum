package com.platinum.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.platinum.backend.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE cpf = :cpf)", nativeQuery = true)
    public boolean isCPFrepeated(String CPF);
    
    @Query(value = "SELECT EXISTS(SELECT true FROM cliente WHERE email = :email)", nativeQuery = true)
    public boolean isEmailrepeated(String email);

    @Query(value = "SELECT id, name, password_hash FROM cliente where email = :email", nativeQuery = true)
    public Cliente getByEmail(String email);
}
