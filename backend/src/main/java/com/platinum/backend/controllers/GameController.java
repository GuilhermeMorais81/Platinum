package com.platinum.backend.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.platinum.backend.DTOs.GameDto;
import com.platinum.backend.DTOs.GameSummary;
import com.platinum.backend.repositories.GameRepository;
import com.platinum.backend.services.GameServices;
import com.platinum.backend.shared.ExceptionHandler;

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
            ResponseEntity.ok(creation.getValue());
        }
        catch(Exception e) {
            return ResponseEntity.internalServerError().body(ExceptionHandler.handle(e));
        }
    }

    @GetMapping("/games")
    public ResponseEntity<List<GameSummary>> list() {
        return ResponseEntity.ok(games.list());
    }

    @GetMapping("/games/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int id) {
        return !games.existsById(id) ?
            ResponseEntity.badRequest().body("Jogo não encontrado") :
            ResponseEntity.ok(games.findById(id));
    }

    @PatchMapping("/games/{id}")
    public ResponseEntity<?> decreaseStock(@PathVariable ("id") int id, @RequestBody int decrease) {
        var operation = services.decreaseStock(id, decrease);
        return operation.isFailure() ? 
            ResponseEntity.badRequest().body(operation.getErrorMsg()) : 
            ResponseEntity.noContent().build();
    }
}
