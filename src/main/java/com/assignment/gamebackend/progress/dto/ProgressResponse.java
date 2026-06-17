package com.assignment.gamebackend.progress.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Player progress response")
public class ProgressResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "1")
    private Long playerId;

    @Schema(example = "25")
    private Integer level;

    @Schema(example = "7")
    private Integer rank;

    @Schema(example = "45000")
    private Long gold;

    @Schema(example = "15000")
    private Long cash;

    @Schema(example = "2000")
    private Long gems;

    @Schema(example = "30")
    private Integer rewardsCollected;
}
