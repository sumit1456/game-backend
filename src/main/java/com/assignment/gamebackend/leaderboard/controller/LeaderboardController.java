package com.assignment.gamebackend.leaderboard.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.leaderboard.dto.LeaderboardResponse;
import com.assignment.gamebackend.leaderboard.service.LeaderboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leaderboards")
@RequiredArgsConstructor
@Validated
@Tag(name = "Leaderboard Management", description = "Endpoints for retrieving game leaderboards")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    @GetMapping("/games/{gameId}")
    @Operation(summary = "Get leaderboard ranking for a game")
    public ResponseEntity<ApiResponse<LeaderboardResponse>> getLeaderboard(
            @Parameter(description = "Game ID", example = "2")
            @PathVariable @Min(value = 1, message = "Game ID must be at least 1") Long gameId,
            @Parameter(description = "Number of top players to return", example = "5")
            @RequestParam(defaultValue = "10") int topX,
            @Parameter(description = "Filter by country", example = "Japan")
            @RequestParam(required = false) @Size(max = 100, message = "Country cannot exceed 100 characters") String country) {
        LeaderboardResponse response = leaderboardService.getLeaderboard(gameId, topX, country);
        return ResponseEntity.ok(ApiResponse.success(response, "Leaderboard retrieved successfully"));
    }
}
