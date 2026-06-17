package com.assignment.gamebackend.player.dto;

import com.assignment.gamebackend.player.entity.Platform;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePlayerRequest {

    @Size(min = 1, max = 100, message = "Username must be between 1 and 100 characters")
    @Schema(example = "mike_updated")
    private String username;

    @Schema(example = "WEB")
    private Platform platform;

    @Size(max = 100, message = "Country cannot exceed 100 characters")
    @Schema(example = "Germany")
    private String country;
}
