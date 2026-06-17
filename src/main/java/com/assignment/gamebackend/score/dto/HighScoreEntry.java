package com.assignment.gamebackend.score.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class HighScoreEntry {
    private Long playerId;
    private String username;
    private String country;
    private Long maxScore;
}
