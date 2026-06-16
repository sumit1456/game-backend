package com.assignment.gamebackend.score.service;

import com.assignment.gamebackend.common.exception.ResourceNotFoundException;
import com.assignment.gamebackend.player.entity.Player;
import com.assignment.gamebackend.player.repository.PlayerRepository;
import com.assignment.gamebackend.score.dto.SubmitScoreRequest;
import com.assignment.gamebackend.score.entity.Score;
import com.assignment.gamebackend.score.repository.ScoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ScoreService {

    private final ScoreRepository scoreRepository;
    private final PlayerRepository playerRepository;

    @Transactional
    public void submitScore(SubmitScoreRequest request) {
        Player player = playerRepository.findById(request.getPlayerId())
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + request.getPlayerId()));

        Score score = Score.builder()
                .player(player)
                .gameId(request.getGameId())
                .score(request.getScore())
                .build();

        scoreRepository.save(score);
    }
}
