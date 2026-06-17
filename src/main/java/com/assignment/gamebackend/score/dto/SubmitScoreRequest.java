package com.assignment.gamebackend.score.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmitScoreRequest {

    @NotNull(message = "Player ID is required")
    @Min(value = 1, message = "Player ID must be at least 1")
    @Schema(example = "10")
    private Long playerId;

    @NotNull(message = "Game ID is required")
    @Min(value = 1, message = "Game ID must be at least 1")
    @Max(value = 9999, message = "Game ID cannot exceed 9999")
    @Schema(example = "3")
    private Long gameId;

    @NotNull(message = "Score is required")
    @Min(value = 0, message = "Score cannot be negative")
    @Max(value = 999_999_999, message = "Score cannot exceed 999,999,999")
    @Schema(example = "15000")
    private Long score;
}
