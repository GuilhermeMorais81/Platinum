package com.platinum.backend.data.projections;

import java.time.LocalDate;

public interface GameProjection {
    int getId();
    String getTitle();
    double getPrice();
    double getSalesPercent();
    LocalDate getReleaseDate();
    int getStock();
    String getDescription();
}
