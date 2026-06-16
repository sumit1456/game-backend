package com.assignment.gamebackend.player.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.player.dto.CreatePlayerRequest;
import com.assignment.gamebackend.player.dto.PlayerResponse;
import com.assignment.gamebackend.player.dto.UpdatePlayerRequest;
import com.assignment.gamebackend.player.service.PlayerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
@Tag(name = "Player Management", description = "Endpoints for player registration and details")
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping
    @Operation(summary = "Register a new player")
    public ResponseEntity<ApiResponse<PlayerResponse>> registerPlayer(@Valid @RequestBody CreatePlayerRequest request) {
        PlayerResponse response = playerService.registerPlayer(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Player registered successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update player details")
    public ResponseEntity<ApiResponse<PlayerResponse>> updatePlayer(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePlayerRequest request) {
        PlayerResponse response = playerService.updatePlayer(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Player updated successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get player details by ID")
    public ResponseEntity<ApiResponse<PlayerResponse>> getPlayerById(@PathVariable Long id) {
        PlayerResponse response = playerService.getPlayerById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Player retrieved successfully"));
    }

    @GetMapping("/device/{deviceId}")
    @Operation(summary = "Get player details by Device ID")
    public ResponseEntity<ApiResponse<PlayerResponse>> getPlayerByDeviceId(@PathVariable String deviceId) {
        PlayerResponse response = playerService.getPlayerByDeviceId(deviceId);
        return ResponseEntity.ok(ApiResponse.success(response, "Player retrieved successfully"));
    }
}
