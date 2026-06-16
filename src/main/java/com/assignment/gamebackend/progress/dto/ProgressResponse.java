package com.assignment.gamebackend.progress.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgressResponse {
    private Long id;
    private Long playerId;
    private Integer level;
    private Integer rank;
    private Long gold;
    private Long cash;
    private Long gems;
    private Integer rewardsCollected;
}
