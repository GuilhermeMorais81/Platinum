package com.platinum.backend.models;

import java.time.LocalDate;

import com.platinum.backend.DTOs.GameDto;
import com.platinum.backend.DTOs.GameSummary;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Setter;
@Entity 
public class Game {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true)
    private String title;
    
    private double price;
    private double salesPercent;
    private LocalDate releaseDate;
    private String description;
    private double stock;

    @Lob 
    @Column(name = "image", columnDefinition = "VARBINARY(MAX)")
    private @Setter byte[] image;

    public Game(String title, double price, double salesPercent, LocalDate releaseDate, String description,
            double stock) {
        this.title = title;
        this.price = price;
        this.salesPercent = salesPercent;
        this.releaseDate = releaseDate;
        this.description = description;
        this.stock = stock;
    }

    public static Game toEntity(GameDto dto) {
        return new Game(
            dto.title(), 
            dto.price(), 
            dto.salesPercent(), 
            dto.releaseDate(), 
            dto.description(),
            dto.stock()
        );
    }

    public static GameSummary toGameSummary(Game game) {
        return new GameSummary(
            game.id, 
            game.title, 
            game.price, 
            game.salesPercent, 
            game.image
        );
    }
}
