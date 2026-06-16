package com.assignment.gamebackend.player.dto;

import com.assignment.gamebackend.player.entity.Platform;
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
    private String username;

    @NotBlank(message = "Device ID is required")
    @Size(min = 1, max = 255, message = "Device ID must be between 1 and 255 characters")
    private String deviceId;

    @NotNull(message = "Platform is required")
    private Platform platform;

    @Size(max = 100, message = "Country cannot exceed 100 characters")
    private String country;
}
