package com.assignment.gamebackend.progress.dto;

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
public class SaveProgressRequest {

    @NotNull(message = "Level is required")
    @Min(value = 1, message = "Level must be at least 1")
    @Max(value = 9999, message = "Level cannot exceed 9999")
    @Schema(example = "25")
    private Integer level;

    @NotNull(message = "Rank is required")
    @Min(value = 0, message = "Rank cannot be negative")
    @Max(value = 9999, message = "Rank cannot exceed 9999")
    @Schema(example = "7")
    private Integer rank;

    @NotNull(message = "Gold is required")
    @Min(value = 0, message = "Gold cannot be negative")
    @Max(value = 999_999_999, message = "Gold cannot exceed 999,999,999")
    @Schema(example = "45000")
    private Long gold;

    @NotNull(message = "Cash is required")
    @Min(value = 0, message = "Cash cannot be negative")
    @Max(value = 999_999_999, message = "Cash cannot exceed 999,999,999")
    @Schema(example = "15000")
    private Long cash;

    @NotNull(message = "Gems is required")
    @Min(value = 0, message = "Gems cannot be negative")
    @Max(value = 999_999_999, message = "Gems cannot exceed 999,999,999")
    @Schema(example = "2000")
    private Long gems;

    @NotNull(message = "Rewards collected count is required")
    @Min(value = 0, message = "Rewards collected cannot be negative")
    @Max(value = 9999, message = "Rewards collected cannot exceed 9999")
    @Schema(example = "30")
    private Integer rewardsCollected;
}
