package com.platinum.backend.services;

import org.springframework.stereotype.Service;

import com.platinum.backend.DTOs.GameDto;
import com.platinum.backend.models.Game;
import com.platinum.backend.repositories.GameRepository;
import com.platinum.backend.shared.Result;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class GameServices {
    private final GameRepository games;

    public Result<Game> create(GameDto game) throws Exception {
        if(games.isRepeatedTitle(game.title()) == 1)
            return Result.failure("Jogo com mesmo nome já foi criado.");
        if(game.image().isEmpty())
            return Result.failure("Imagem não recebida");
        if(!game.image().getContentType().startsWith("image/"))
            return Result.failure("Arquivo invalido. Deve ser uma imagem");
        var newGame = Game.toEntity(game);
        return Result.success(games.save(newGame));
    }

    public Result<Void> decreaseStock(int id, int decrease) {
        if(decrease <= 0) return Result.failure("decrescimo de estoque invalido");
        if(!games.existsById(id)) return Result.failure("Jogo não encontrado");
        if(games.getStock(id) < decrease) Result.failure("decrescimo excede o numero de estoque");
        games.decreaseStock(id, decrease);
        return Result.success(null);
    }
}
