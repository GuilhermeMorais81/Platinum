package com.platinum.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.platinum.backend.models.Pedido;
import com.platinum.backend.services.PedidoServices;
import com.platinum.backend.shared.ExceptionHandler;

import lombok.RequiredArgsConstructor;

@RestController 
@CrossOrigin("*")
@RequiredArgsConstructor 
public class PedidoController {

    private final PedidoServices pedidoServices;

    @PostMapping("/pedidos")
    public ResponseEntity<?> save(@RequestBody Pedido pedido) {
        try {
            var result = pedidoServices.save(pedido);
            return result.isFailure() ? 
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result.getErrorMsg()) :
                ResponseEntity.ok(result.getValue());
        }
        catch(Exception e) {
            return ResponseEntity.internalServerError().body(ExceptionHandler.handle(e));
        }
    }
}
