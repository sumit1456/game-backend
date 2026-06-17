package com.assignment.gamebackend.score.repository;

import com.assignment.gamebackend.score.dto.HighScoreEntry;
import com.assignment.gamebackend.score.entity.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {

    @Query(value = "SELECT player_id AS playerId, username, country, MAX(score) AS maxScore " +
           "FROM scores s " +
           "JOIN players p ON s.player_id = p.id " +
           "WHERE s.game_id = :gameId " +
           "GROUP BY player_id, username, country " +
           "ORDER BY maxScore DESC " +
           "LIMIT :topX", nativeQuery = true)
    List<HighScoreEntry> findHighScoresByGameId(@Param("gameId") Long gameId, @Param("topX") int topX);

    @Query(value = "SELECT player_id AS playerId, username, country, MAX(score) AS maxScore " +
           "FROM scores s " +
           "JOIN players p ON s.player_id = p.id " +
           "WHERE s.game_id = :gameId AND p.country = :country " +
           "GROUP BY player_id, username, country " +
           "ORDER BY maxScore DESC " +
           "LIMIT :topX", nativeQuery = true)
    List<HighScoreEntry> findHighScoresByGameIdAndCountry(@Param("gameId") Long gameId, @Param("country") String country, @Param("topX") int topX);
}
