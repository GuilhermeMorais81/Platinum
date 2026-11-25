package com.platinum.backend.DTOs;

import java.time.LocalDate;

import org.springframework.web.multipart.MultipartFile;

public record GameDto(
    String title, 
    double price, 
    double salesPercent, 
    LocalDate releaseDate, 
    String description,
    double stock,
    MultipartFile image
) {}
