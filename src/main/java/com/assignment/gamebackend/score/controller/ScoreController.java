package com.assignment.gamebackend.score.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.score.dto.SubmitScoreRequest;
import com.assignment.gamebackend.score.dto.SubmitScoreResponse;
import com.assignment.gamebackend.score.service.ScoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scores")
@RequiredArgsConstructor
@Tag(name = "Score Management", description = "Endpoints for submitting player scores")
public class ScoreController {

    private final ScoreService scoreService;

    @PostMapping
    @Operation(summary = "Submit a score for a player")
    public ResponseEntity<ApiResponse<SubmitScoreResponse>> submitScore(@Valid @RequestBody SubmitScoreRequest request) {
        SubmitScoreResponse response = scoreService.submitScore(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Score submitted successfully"));
    }
}
