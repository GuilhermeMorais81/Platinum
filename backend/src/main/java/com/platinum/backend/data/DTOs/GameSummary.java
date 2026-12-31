package com.platinum.backend.data.DTOs;

import com.platinum.backend.models.Game;

public record GameSummary(int id, String title, double price, double salesPercent) {
    public GameSummary(Game game) {
        this(
            game.getId(), 
            game.getTitle(), 
            game.getPrice(), 
            game.getSalesPercent()
        );
    }
}
