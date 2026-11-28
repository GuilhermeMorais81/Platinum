package com.platinum.backend.models;

import java.time.LocalDate;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.platinum.backend.data.DTOs.GameDto;
import com.platinum.backend.data.DTOs.GameSummary;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Getter;
import lombok.Setter;

@Entity 
public class Game {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private @Getter int id;

    @Column(unique = true)
    private @Getter String title;
    
    private double price;
    private double salesPercent;
    private LocalDate releaseDate;
    @Column(columnDefinition = "TEXT")
    private String description;
    private @Getter int stock;

    @Lob
    @JdbcTypeCode(SqlTypes.BINARY)
    @Column(columnDefinition = "BYTEA") 
    private @Setter byte[] image;

    public Game(String title, double price, double salesPercent, LocalDate releaseDate, String description,
            int stock, byte[] image) {
        this.title = title;
        this.price = price;
        this.salesPercent = salesPercent;
        this.releaseDate = releaseDate;
        this.description = description;
        this.stock = stock;
        this.image = image;
    }

    public Game() {}

    public static Game toEntity(GameDto dto) throws Exception {
        return new Game(
            dto.title(), 
            dto.price(), 
            dto.salesPercent(), 
            dto.releaseDate(), 
            dto.description(),
            dto.stock(),
            dto.image().getBytes()
        );
    }

    public static GameSummary toGameSummary(Game game) {
        return new GameSummary(
            game.id, 
            game.title, 
            game.price, 
            game.salesPercent
        );
    }
}
