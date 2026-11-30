package com.platinum.backend.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.platinum.backend.data.DTOs.ChangePasswdReq;
import com.platinum.backend.data.DTOs.LoginReq;
import com.platinum.backend.data.DTOs.LoginRes;
import com.platinum.backend.data.DTOs.SignUpReq;
import com.platinum.backend.models.Cliente;
import com.platinum.backend.repositories.ClienteRepository;
import com.platinum.backend.shared.Result;

@Service 
public class ClienteServices {
    private final ClienteRepository clientes;

    public ClienteServices(ClienteRepository clientes) {
        this.clientes = clientes;
    }

    public Result<Cliente> create(SignUpReq signUpReq) {
        var cliente = Cliente.toEntity(signUpReq);
        if(clientes.isCPFrepeated(cliente.getCpf())) 
            return Result.failure("CPF já está sendo usado.");
        if(clientes.isEmailrepeated(cliente.getEmail()))
            return Result.failure("Email já está sendo usado");
        if(clientes.isPhoneNumberRepeated(cliente.getPhoneNumber()))
            return Result.failure("Numero de telefone já está sendo usado");
        clientes.save(cliente);
        return Result.success(null);
    }

    public LoginRes login(LoginReq loginReq) {
        var encoder = new BCryptPasswordEncoder();
        var foundCliente = clientes.getByEmail(loginReq.email());
        if(foundCliente.isEmpty()) return null;
        if(!encoder.matches(loginReq.password(), foundCliente.get().getPasswordHash())) return null;
        return Cliente.toLoginRes(foundCliente.get());
    }

    public Result<Void> updatePassword(ChangePasswdReq passwdReq) {
        var encoder = new BCryptPasswordEncoder();
        var update = clientes.updatePassword(passwdReq.id(), encoder.encode(passwdReq.password()));
        return update == 0 ? Result.failure("cliente não encontrado") : Result.success(null);
    }
}
