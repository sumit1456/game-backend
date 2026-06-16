package com.assignment.gamebackend.progress.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.progress.dto.ProgressResponse;
import com.assignment.gamebackend.progress.dto.SaveProgressRequest;
import com.assignment.gamebackend.progress.service.ProgressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/players/{playerId}/progress")
@RequiredArgsConstructor
@Validated
@Tag(name = "Player Progress Management", description = "Endpoints for saving and retrieving player progress")
public class ProgressController {

    private final ProgressService progressService;

    @GetMapping
    @Operation(summary = "Get progress of a player")
    public ResponseEntity<ApiResponse<ProgressResponse>> getProgress(
            @PathVariable @Min(value = 1, message = "Player ID must be at least 1") Long playerId) {
        ProgressResponse response = progressService.getProgressByPlayerId(playerId);
        return ResponseEntity.ok(ApiResponse.success(response, "Progress retrieved successfully"));
    }

    @PostMapping
    @Operation(summary = "Save or update progress of a player")
    public ResponseEntity<ApiResponse<ProgressResponse>> saveProgress(
            @PathVariable @Min(value = 1, message = "Player ID must be at least 1") Long playerId,
            @Valid @RequestBody SaveProgressRequest request) {
        ProgressResponse response = progressService.saveProgress(playerId, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Progress saved successfully"));
    }
}
