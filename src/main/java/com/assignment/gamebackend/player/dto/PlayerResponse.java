package com.assignment.gamebackend.player.dto;

import com.assignment.gamebackend.player.entity.Platform;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Player response")
public class PlayerResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "mike")
    private String username;

    @Schema(example = "IOS")
    private Platform platform;

    @Schema(example = "Canada")
    private String country;

    @Schema(example = "2025-01-15T10:30:00")
    private LocalDateTime createdAt;
}
