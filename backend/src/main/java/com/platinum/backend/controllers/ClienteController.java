package com.platinum.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.platinum.backend.data.DTOs.ChangePasswdReq;
import com.platinum.backend.data.DTOs.LoginReq;
import com.platinum.backend.data.DTOs.PasswdRecover;
import com.platinum.backend.data.DTOs.SignUpReq;
import com.platinum.backend.repositories.ClienteRepository;
import com.platinum.backend.services.ClienteServices;
import com.platinum.backend.services.EmailServices;
import com.platinum.backend.shared.ExceptionHandler;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin("*")
@RequiredArgsConstructor 
public class ClienteController {

    private final ClienteServices clienteServices;
    private final ClienteRepository clientes;
    private final EmailServices emailServices;

    @PostMapping("/clientes")
    public ResponseEntity<?> signUp(@RequestBody SignUpReq cliente) {
        try {
            var creation = clienteServices.create(cliente);
            if(creation.isFailure())
                return ResponseEntity.badRequest().body(creation.getErrorMsg());
            return ResponseEntity.noContent().build();
        }
        catch(Exception e) {
            return ResponseEntity.internalServerError().body(ExceptionHandler.handle(e));
        }
    }

    @PostMapping("/clientes/login")
    public ResponseEntity<?> login(@RequestBody LoginReq loginReq) {
        try {
            var attempt = clienteServices.login(loginReq);
            return attempt == null ?
                ResponseEntity.badRequest().body("Email ou senha estão incorretos") :
                ResponseEntity.ok(attempt);
        }
        catch(Exception e) {
            return ResponseEntity.internalServerError().body(ExceptionHandler.handle(e));
        }
    }

    @PostMapping("/clientes/change-passwd")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswdReq passwdReq) {
        var update = clienteServices.updatePassword(passwdReq);
        return update.isFailure() ? 
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(update.getErrorMsg()) :
            ResponseEntity.noContent().build();
    }

    @PostMapping("/password-recovery")
    public ResponseEntity<?> sendEmail(@RequestBody PasswdRecover passwdRecover) {
        try {
            clienteServices.recoverPassword(passwdRecover);
            return ResponseEntity.ok().build();
        }
        catch(Exception e) {
            return ResponseEntity.internalServerError().body(ExceptionHandler.handle(e));
        }
    }
}
