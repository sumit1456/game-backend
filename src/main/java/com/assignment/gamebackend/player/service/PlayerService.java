package com.assignment.gamebackend.player.service;

import com.assignment.gamebackend.common.exception.DuplicateResourceException;
import com.assignment.gamebackend.common.exception.ResourceNotFoundException;
import com.assignment.gamebackend.player.dto.CreatePlayerRequest;
import com.assignment.gamebackend.player.dto.PlayerResponse;
import com.assignment.gamebackend.player.dto.UpdatePlayerRequest;
import com.assignment.gamebackend.player.entity.Player;
import com.assignment.gamebackend.player.mapper.PlayerMapper;
import com.assignment.gamebackend.player.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public PlayerResponse registerPlayer(CreatePlayerRequest request) {
        try {
            Player player = playerMapper.toEntity(request);
            Player savedPlayer = playerRepository.saveAndFlush(player);

            eventPublisher.publishEvent(savedPlayer);

            return playerMapper.toResponse(savedPlayer);
        } catch (org.springframework.dao.DataIntegrityViolationException ex) {
            throw new DuplicateResourceException("Player with device ID " + request.getDeviceId() + " is already registered");
        }
    }

    @Transactional(readOnly = true)
    public PlayerResponse getPlayerById(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + id));
        return playerMapper.toResponse(player);
    }

    @Transactional
    public PlayerResponse updatePlayer(Long id, UpdatePlayerRequest request) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + id));

        if (request.getUsername() != null) {
            player.setUsername(request.getUsername());
        }
        if (request.getPlatform() != null) {
            player.setPlatform(request.getPlatform());
        }
        if (request.getCountry() != null) {
            player.setCountry(request.getCountry());
        }

        Player updatedPlayer = playerRepository.save(player);
        return playerMapper.toResponse(updatedPlayer);
    }

    @Transactional(readOnly = true)
    public PlayerResponse getPlayerByDeviceId(String deviceId) {
        Player player = playerRepository.findByDeviceId(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with device ID: " + deviceId));
        return playerMapper.toResponse(player);
    }
}
