package com.platinum.backend.models;

import com.platinum.backend.data.DTOs.LoginRes;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;

@Entity 
public class Cliente {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private int id;
    private String name;
    private @Getter String passwordHash;
    private @Getter String email;
    private @Getter String cpf;
    private String phoneNumber;

    public static LoginRes toLoginRes(Cliente cliente) {
        return new LoginRes(cliente.id, cliente.email);
    }
}
