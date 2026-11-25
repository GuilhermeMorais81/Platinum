package com.platinum.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.platinum.backend.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    @Query(value = "SELECT EXISTS(SELECT 1 FROM cliente WHERE CPF =: CPF)", nativeQuery = true)
    public int isCPFrepeated(String CPF);
    
    @Query(value = "SELECT EXISTS(SELECT 1 FROM cliente WHERE email =: email)", nativeQuery = true)
    public int isEmailrepeated(String email);

    @Query(value = "SELECT id, name, password_hash FROM cliente where email =: email", nativeQuery = true)
    public Cliente getByEmail(String email);
}
