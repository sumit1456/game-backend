package com.assignment.gamebackend.score.service;

import com.assignment.gamebackend.common.exception.ResourceNotFoundException;
import com.assignment.gamebackend.player.entity.Player;
import com.assignment.gamebackend.player.repository.PlayerRepository;
import com.assignment.gamebackend.score.dto.SubmitScoreRequest;
import com.assignment.gamebackend.score.dto.SubmitScoreResponse;
import com.assignment.gamebackend.score.entity.Score;
import com.assignment.gamebackend.score.repository.ScoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service for submitting player scores.
 * Scores are append-only — each submission creates a new record.
 */
@Service
@RequiredArgsConstructor
public class ScoreService {

    private final ScoreRepository scoreRepository;
    private final PlayerRepository playerRepository;

    /** Submits a new score. Returns the submitted score value, username, and player ID. */
    @Transactional
    public SubmitScoreResponse submitScore(SubmitScoreRequest request) {
        Player player = playerRepository.findById(request.getPlayerId())
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + request.getPlayerId()));

        Score score = Score.builder()
                .player(player)
                .gameId(request.getGameId())
                .score(request.getScore())
                .build();

        Score saved = scoreRepository.save(score);

        return SubmitScoreResponse.builder()
                .playerId(player.getId())
                .username(player.getUsername())
                .score(saved.getScore())
                .build();

    }

}
