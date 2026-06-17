package com.assignment.gamebackend.score.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmitScoreResponse {
    private Long playerId;
    private String username;
    private Long score;
}
