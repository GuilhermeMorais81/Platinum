package com.platinum.backend.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.platinum.backend.models.Game;
import com.platinum.backend.models.ItemPedido;
import com.platinum.backend.repositories.GameRepository;
import com.platinum.backend.repositories.ItemPedidoRepository;
import com.platinum.backend.repositories.PedidoRepository;
import com.platinum.backend.shared.Result;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ItemPedidoServices {

    private final ItemPedidoRepository itemPedidos;
    private final GameRepository games;
    private final PedidoRepository pedidos;

    public Result<List<ItemPedido>> handle(List<ItemPedido> itens) {
        var result = isValidQuantity(getStockUpdates(itens));
        
        if(result.isFailure())
            return Result.failure(result.getErrorMsg());
        return Result.success(itens);
    } 

    public void save(List<ItemPedido> itens, int pedidoId) {
        assignForeignKey(itens, pedidoId);
        itemPedidos.saveAll(itens);
    }

    public void assignForeignKey(List<ItemPedido> itens, int pedidoId) {
        var pedido = pedidos.getReferenceById(pedidoId);
        for(var item : itens)
            item.setPedido(pedido);
    }

    public Result<Void> isValidQuantity(Map<Integer, Integer> gameIds) {
        var gamesToUpdate = games.findAllById(gameIds.keySet());
        if(gameIds.size() != gamesToUpdate.size())
            return Result.failure("Algum dos jogos não foram encontrados");
        var check = checkStock(gamesToUpdate, gameIds);
        if(check.isFailure())
            return Result.failure(check.getErrorMsg());
        for(var game : gamesToUpdate) {
            games.decreaseStock(game.getId(), gameIds.get(game.getId()));
        }
        return Result.success(null);
    }

    public HashMap<Integer, Integer> getStockUpdates(List<ItemPedido> itens) {
        var map = new HashMap<Integer, Integer>();
        for(var item : itens) {
            map.put(item.getGameId(), item.getQuantity());
        }
        return map;
    }

    public Result<Void> checkStock(List<Game> games, Map<Integer, Integer> gameIds) {
        for(var game : games) {
            if(game.getStock() < gameIds.get(game.getId()))
                return Result.failure("pedido de " + game.getTitle() + " tem quantidade maior que o estoque");
        }
        return Result.success(null);
    }
}
