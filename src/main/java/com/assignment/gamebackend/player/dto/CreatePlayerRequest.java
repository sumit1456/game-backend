package com.assignment.gamebackend.player.dto;

import com.assignment.gamebackend.player.entity.Platform;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreatePlayerRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 1, max = 100, message = "Username must be between 1 and 100 characters")
    @Schema(example = "mike")
    private String username;

    @NotBlank(message = "Device ID is required")
    @Size(min = 1, max = 255, message = "Device ID must be between 1 and 255 characters")
    @Schema(example = "dev-xyz-999")
    private String deviceId;

    @NotNull(message = "Platform is required")
    @Schema(example = "IOS")
    private Platform platform;

    @Size(max = 100, message = "Country cannot exceed 100 characters")
    @Schema(example = "Canada")
    private String country;
}
