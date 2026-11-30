package com.platinum.backend.services;

import java.util.UUID;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.platinum.backend.data.DTOs.ChangePasswdReq;
import com.platinum.backend.data.DTOs.LoginReq;
import com.platinum.backend.data.DTOs.LoginRes;
import com.platinum.backend.data.DTOs.PasswdRecover;
import com.platinum.backend.data.DTOs.SignUpReq;
import com.platinum.backend.models.Cliente;
import com.platinum.backend.repositories.ClienteRepository;
import com.platinum.backend.shared.Result;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ClienteServices {
    private final ClienteRepository clientes;
    private final EmailServices emailServices;

    public Result<Cliente> create(SignUpReq signUpReq) {
        var cliente = Cliente.toEntity(signUpReq);
        if(clientes.isCPFrepeated(cliente.getCpf())) 
            return Result.failure("CPF já está sendo usado.");
        if(clientes.isEmailRegistered(cliente.getEmail()))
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

    public void recoverPassword(PasswdRecover passwdRecover) {
        var cliente = clientes.getByEmail(passwdRecover.email());
        var newPasswd = UUID.randomUUID().toString();
        if(cliente.isPresent()) {
            updatePassword(new ChangePasswdReq(cliente.get().getId(), newPasswd));
            emailServices.send(
                passwdRecover.email(),
                "Pedido de recuperação de Senha - Platinum", 
                "Prezado(a) " + cliente.get().getName() + ",\n" +
                "Recebemos uma solicitação para redefinir a senha da sua conta na Platinum.\n\n" + 
                "Sua nova senha é: " + newPasswd + ". Ao entrar em sua conta, recomendamos que altere sua senha.\n\n" +
                "Se você não solicitou a alteração de senha, pode ignorar este e-mail.\n" + 
                "Atenciosamente,\nEquipe Platinum"
            );
        }
    }
}
