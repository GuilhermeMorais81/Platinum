package com.platinum.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.platinum.backend.data.DTOs.GameDto;
import com.platinum.backend.repositories.GameRepository;
import com.platinum.backend.services.GameServices;
import com.platinum.backend.shared.ExceptionHandler;
import com.platinum.backend.shared.HttpHeaderHandler;

import lombok.RequiredArgsConstructor;

@RestController 
@CrossOrigin("*")
@RequiredArgsConstructor 
public class GameController {
    private final GameServices services;
    private final GameRepository games;

    @PostMapping("/games")
    public ResponseEntity<?> create(@ModelAttribute GameDto game) {
        try {
            var creation = services.create(game);
            return creation.isFailure() ? 
            ResponseEntity.badRequest().body(creation.getErrorMsg()) :
            ResponseEntity.noContent().build();
        }
        catch(Exception e) {
            return ResponseEntity.internalServerError().body(ExceptionHandler.handle(e));
        }
    }

    @GetMapping("/games")
    public ResponseEntity<?> list(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int pageSize
    ) {
        return ResponseEntity.ok(
            games.list(page * pageSize, pageSize)
        );
    }

    @GetMapping("/games/search={title}")
    public ResponseEntity<?> searchByTitle(@PathVariable("title") String title) {
        return ResponseEntity.ok(games.searchByTitle(title));
    }

    @GetMapping("/games/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int id) {
        var game = games.getById(id);
        return game.isPresent() ? 
        ResponseEntity.ok(game.get()) :
        ResponseEntity.status(HttpStatus.NOT_FOUND).body("Jogo não encontrado");
    }

    @PatchMapping("/games/{id}")
    public ResponseEntity<?> decreaseStock(@PathVariable ("id") int id, @RequestBody int decrease) {
        var operation = services.decreaseStock(id, decrease);
        return operation.isFailure() ? 
            ResponseEntity.badRequest().body(operation.getErrorMsg()) : 
            ResponseEntity.noContent().build();
    }

    @GetMapping("games/{id}/image")
    public ResponseEntity<?> getImage(@PathVariable("id") int id) {
        var image = games.getGameImg(id);
        if(image.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Imagem não encontrada");
        var headers = HttpHeaderHandler.defGameImgHeader(id);
        return ResponseEntity
            .ok()
            .headers(headers)
            .body(image.get());
    }
}
