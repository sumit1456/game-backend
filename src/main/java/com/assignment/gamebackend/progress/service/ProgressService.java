package com.assignment.gamebackend.progress.service;

import com.assignment.gamebackend.common.exception.ResourceNotFoundException;
import com.assignment.gamebackend.player.entity.Player;
import com.assignment.gamebackend.player.repository.PlayerRepository;
import com.assignment.gamebackend.progress.dto.ProgressResponse;
import com.assignment.gamebackend.progress.dto.SaveProgressRequest;
import com.assignment.gamebackend.progress.entity.PlayerProgress;
import com.assignment.gamebackend.progress.repository.ProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service for managing player progress (level, rank, currency).
 * Listens for PlayerRegisteredEvent to auto-create progress records.
 */
@Service
@RequiredArgsConstructor
public class ProgressService {

    private final ProgressRepository progressRepository;
    private final PlayerRepository playerRepository;

    /** Event listener — initializes progress with default values on player registration. */
    @EventListener
    @Transactional
    public void handlePlayerRegistered(Player player) {
        PlayerProgress progress = PlayerProgress.builder()
                .player(player)
                .level(1)
                .rank(0)
                .gold(0L)
                .cash(0L)
                .gems(0L)
                .rewardsCollected(0)
                .build();
        progressRepository.save(progress);
    }

    /** Fetches progress for a given player. */
    @Transactional(readOnly = true)
    public ProgressResponse getProgressByPlayerId(Long playerId) {
        PlayerProgress progress = progressRepository.findByPlayerId(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Progress not found for player ID: " + playerId));
        return mapToResponse(progress);
    }

    /** Creates or updates progress. Race-condition safe via DB constraint + catch pattern. */
    @Transactional
    public ProgressResponse saveProgress(Long playerId, SaveProgressRequest request) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + playerId));

        PlayerProgress progress;
        try {
            progress = PlayerProgress.builder()
                    .player(player)
                    .level(request.getLevel())
                    .rank(request.getRank())
                    .gold(request.getGold())
                    .cash(request.getCash())
                    .gems(request.getGems())
                    .rewardsCollected(request.getRewardsCollected())
                    .build();
            progress = progressRepository.saveAndFlush(progress);
        } catch (org.springframework.dao.DataIntegrityViolationException ex) {
            progress = progressRepository.findByPlayerId(playerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Progress not found for player ID: " + playerId));
            progress.setLevel(request.getLevel());
            progress.setRank(request.getRank());
            progress.setGold(request.getGold());
            progress.setCash(request.getCash());
            progress.setGems(request.getGems());
            progress.setRewardsCollected(request.getRewardsCollected());
            progress = progressRepository.save(progress);
        }

        return mapToResponse(progress);
    }

    private ProgressResponse mapToResponse(PlayerProgress progress) {
        return ProgressResponse.builder()
                .id(progress.getId())
                .playerId(progress.getPlayer().getId())
                .level(progress.getLevel())
                .rank(progress.getRank())
                .gold(progress.getGold())
                .cash(progress.getCash())
                .gems(progress.getGems())
                .rewardsCollected(progress.getRewardsCollected())
                .build();
    }
}
