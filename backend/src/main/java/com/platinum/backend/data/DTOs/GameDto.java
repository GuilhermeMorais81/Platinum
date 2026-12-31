package com.platinum.backend.data.DTOs;

import java.time.LocalDate;

import org.springframework.web.multipart.MultipartFile;

import com.platinum.backend.models.Game;

public record GameDto(
    String title, 
    double price, 
    double salesPercent, 
    LocalDate releaseDate, 
    String description,
    int stock,
    MultipartFile image
) {
    public Game toEntity() throws Exception {
        return new Game(
            title, 
            price, 
            salesPercent, 
            releaseDate, 
            description,
            stock,
            image.getBytes()
        );
    }
}
