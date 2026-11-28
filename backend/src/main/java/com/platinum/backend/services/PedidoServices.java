package com.platinum.backend.services;

import org.springframework.stereotype.Service;

import com.platinum.backend.data.DTOs.PedidoRes;
import com.platinum.backend.models.Pedido;
import com.platinum.backend.repositories.ClienteRepository;
import com.platinum.backend.repositories.PedidoRepository;
import com.platinum.backend.shared.Result;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class PedidoServices {

    private final PedidoRepository pedidos;
    private final ClienteRepository clientes;
    private final ItemPedidoServices itemServices;


    public Result<PedidoRes> save(Pedido pedido) {
        if(!clientes.existsById(pedido.getClienteId()))
            return Result.failure("cliente não encontrado");
        var result = itemServices.handle(pedido.getItens());
        if(result.isFailure()) 
            return Result.failure(result.getErrorMsg());
        pedidos.save(pedido);
        itemServices.save(pedido.getItens(), pedido.getId());
        return Result.success(Pedido.toPedidoRes(pedido.getId()));
    }
}
