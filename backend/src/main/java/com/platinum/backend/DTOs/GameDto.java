package com.platinum.backend.DTOs;

import java.time.LocalDate;

public record GameDto(
    String title, 
    double price, 
    double salesPercent, 
    LocalDate releaseDate, 
    String description,
    double stock
) {}
