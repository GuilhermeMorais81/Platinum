package com.platinum.backend.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.platinum.backend.data.DTOs.LoginReq;
import com.platinum.backend.data.DTOs.LoginRes;
import com.platinum.backend.models.Cliente;
import com.platinum.backend.repositories.ClienteRepository;
import com.platinum.backend.shared.Result;

@Service 
public class ClienteServices {
    private final ClienteRepository clientes;

    public ClienteServices(ClienteRepository clientes) {
        this.clientes = clientes;
    }

    public Result<Void> isValidClientePost(Cliente cliente) {
        if(clientes.isCPFrepeated(cliente.getCpf())) 
            return Result.failure("CPF já está sendo usado.");
        if(clientes.isEmailrepeated(cliente.getEmail()))
            return Result.failure("Email já está sendo usado");
        return Result.success(null);
    }

    public LoginRes login(LoginReq loginReq) {
        var encoder = new BCryptPasswordEncoder();
        var foundCliente = clientes.getByEmail(loginReq.email());
        if(foundCliente == null) return null;
        if(!encoder.matches(loginReq.password(), foundCliente.getPasswordHash())) return null;
        return Cliente.toLoginRes(foundCliente);
    }
}
