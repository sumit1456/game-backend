package com.assignment.gamebackend.score.dto;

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
    private Long playerId;

    @NotNull(message = "Game ID is required")
    private Long gameId;

    @NotNull(message = "Score is required")
    @Min(value = 0, message = "Score cannot be negative")
    private Long score;
}
