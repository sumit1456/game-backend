package com.assignment.gamebackend.player.mapper;

import com.assignment.gamebackend.player.dto.CreatePlayerRequest;
import com.assignment.gamebackend.player.dto.PlayerResponse;
import com.assignment.gamebackend.player.entity.Player;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {

    public Player toEntity(CreatePlayerRequest request) {
        if (request == null) {
            return null;
        }
        return Player.builder()
                .username(request.getUsername())
                .deviceId(request.getDeviceId())
                .platform(request.getPlatform())
                .country(request.getCountry())
                .build();
    }

    public PlayerResponse toResponse(Player player) {
        if (player == null) {
            return null;
        }
        return PlayerResponse.builder()
                .id(player.getId())
                .username(player.getUsername())
                .platform(player.getPlatform())
                .country(player.getCountry())
                .createdAt(player.getCreatedAt())
                .build();
    }
}
