package com.platinum.backend.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.platinum.backend.data.DTOs.LoginReq;
import com.platinum.backend.models.Cliente;
import com.platinum.backend.repositories.ClienteRepository;
import com.platinum.backend.services.ClienteServices;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin("*")
@RequiredArgsConstructor 
public class ClienteController {

    private final ClienteServices clienteServices;
    private final ClienteRepository clientes;

    @PostMapping("/cliente")
    public ResponseEntity<?> signUp(@RequestBody Cliente cliente) {
        var validation = clienteServices.isValidClientePost(cliente);
        if(validation.isFailure())
            return ResponseEntity.badRequest().body(validation.getErrorMsg());
        clientes.save(cliente);
        return ResponseEntity.ok(cliente);
    }

    @PostMapping("/cliente/login")
    public ResponseEntity<?> login(@RequestBody LoginReq loginReq) {
        var attempt = clienteServices.login(loginReq);
        return attempt == null ?
            ResponseEntity.badRequest().body("Email ou senha estão incorretos") :
            ResponseEntity.ok(attempt);
    }
}
