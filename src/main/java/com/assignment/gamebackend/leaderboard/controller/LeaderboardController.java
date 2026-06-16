package com.assignment.gamebackend.leaderboard.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.leaderboard.dto.LeaderboardResponse;
import com.assignment.gamebackend.leaderboard.service.LeaderboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leaderboards")
@RequiredArgsConstructor
@Tag(name = "Leaderboard Management", description = "Endpoints for retrieving game leaderboards")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    @GetMapping("/games/{gameId}")
    @Operation(summary = "Get leaderboard ranking for a game")
    public ResponseEntity<ApiResponse<LeaderboardResponse>> getLeaderboard(
            @PathVariable Long gameId,
            @RequestParam(required = false) String country) {
        LeaderboardResponse response = leaderboardService.getLeaderboard(gameId, country);
        return ResponseEntity.ok(ApiResponse.success(response, "Leaderboard retrieved successfully"));
    }
}
