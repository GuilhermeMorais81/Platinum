package com.platinum.backend.data.DTOs;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.platinum.backend.models.Cliente;

public record SignUpReq(String name, String password, String email, String cpf, String phoneNumber) {
    public Cliente toEntity() {
        var encoder = new BCryptPasswordEncoder();
        return new Cliente(
            name, 
            encoder.encode(password()), 
            email, 
            cpf, 
            phoneNumber
        );
    }
}
