package com.platinum.backend.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.platinum.backend.data.projections.GameProjection;
import com.platinum.backend.data.projections.GameSummaryProjection;
import com.platinum.backend.models.Game;

import jakarta.transaction.Transactional;

public interface GameRepository extends JpaRepository<Game, Integer> {
    @Query(value = "SELECT EXISTS(SELECT true FROM game WHERE LOWER(title) = LOWER(:title))", nativeQuery = true)
    public boolean isRepeatedTitle(String title);

    @Query(value = "SELECT stock FROM game WHERE id = :id", nativeQuery = true)
    public Optional<Integer> getStock(int id);

    @Transactional 
    @Modifying 
    @Query(value = "UPDATE game SET stock = stock - :decrease WHERE id = :id AND stock >= :decrease", nativeQuery = true)
    public void decreaseStock(int id, int decrease);

    @Query(value = """
        SELECT 
            id AS id, 
            title AS title, 
            price AS price, 
            sales_percent AS salesPercent,
            release_date
        FROM game
        ORDER BY release_date DESC
        LIMIT :take OFFSET :skip
    """, nativeQuery = true)
    public List<GameSummaryProjection> list(@Param("skip") int skip, @Param("take") int take);


    @Query(value = """
        SELECT 
            id AS id, 
            title AS title, 
            price AS price, 
            sales_percent AS salesPercent, 
            release_date AS releaseDate, 
            stock AS stock,
            description AS description 
        FROM game 
        WHERE id = :id
    """, nativeQuery = true)
    public Optional<GameProjection> getById(int id);

    @Query(value = """
        SELECT
            image AS image
        FROM game
        WHERE id = :id
    """, nativeQuery = true)
    public Optional<byte[]> getGameImg(int id);

    @Query(value = """
        SELECT 
            id AS id, 
            title AS title, 
            price AS price, 
            sales_percent AS salesPercent 
        FROM game 
        WHERE title ILIKE '%' || :title || '%'
    """, nativeQuery = true)
    public List<GameSummaryProjection> searchByTitle(String title);
}
