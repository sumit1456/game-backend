package com.assignment.gamebackend.score.repository;

import com.assignment.gamebackend.score.entity.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {

    @Query("SELECT s.player.id, s.player.username, s.player.country, MAX(s.score) as maxScore " +
           "FROM Score s " +
           "WHERE s.gameId = :gameId " +
           "GROUP BY s.player.id, s.player.username, s.player.country " +
           "ORDER BY maxScore DESC")
    List<Object[]> findHighScoresByGameId(@Param("gameId") Long gameId);

    @Query("SELECT s.player.id, s.player.username, s.player.country, MAX(s.score) as maxScore " +
           "FROM Score s " +
           "WHERE s.gameId = :gameId AND s.player.country = :country " +
           "GROUP BY s.player.id, s.player.username, s.player.country " +
           "ORDER BY maxScore DESC")
    List<Object[]> findHighScoresByGameIdAndCountry(@Param("gameId") Long gameId, @Param("country") String country);
}
