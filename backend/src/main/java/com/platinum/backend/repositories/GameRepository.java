package com.platinum.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.platinum.backend.DTOs.GameSummary;
import com.platinum.backend.models.Game;

public interface GameRepository extends JpaRepository<Game, Integer> {
    @Query(value = "SELECT EXISTS(SELECT 1 FROM game WHERE title LIKE %:title%)", nativeQuery = true)
    public int isRepeatedTitle(String title);

    @Query(value = "SELECT stock FROM game WHERE id = :id", nativeQuery = true)
    public int getStock(int id);

    @Query(value = "UPDATE game SET stock = stock - :decrease WHERE id = :id AND stock >= :decrease", nativeQuery = true)
    public int decreaseStock(int id, int decrease);

    @Query(value = "SELECT id, title, price, sales_percent, image FROM game", nativeQuery = true)
    public List<GameSummary> list();
}
