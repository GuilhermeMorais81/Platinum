package com.platinum.backend.models;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.platinum.backend.data.DTOs.LoginRes;
import com.platinum.backend.data.DTOs.SignUpReq;
import com.platinum.backend.data.projections.LogInProjection;

import jakarta.persistence.Column;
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
    @Column(unique = true)
    private @Getter String email;
    @Column(unique = true)
    private @Getter String cpf;
    @Column(unique = true)
    private @Getter String phoneNumber;

    public Cliente() {}

    public Cliente(String name, String passwordHash, String email, String cpf, String phoneNumber) {
        this.name = name;
        this.passwordHash = passwordHash;
        this.email = email.trim().toLowerCase();
        this.cpf = cpf;
        this.phoneNumber = phoneNumber;
    }

    public static LoginRes toLoginRes(LogInProjection logInProj) {
        return new LoginRes(logInProj.getId(), logInProj.getName());
    }

    public static Cliente toEntity(SignUpReq signUpReq) {
        var encoder = new BCryptPasswordEncoder();
        return new Cliente(
            signUpReq.name(),
            encoder.encode(signUpReq.password()),
            signUpReq.email(),
            signUpReq.cpf(),
            signUpReq.phoneNumber()
        );
    }
}
