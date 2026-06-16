package com.assignment.gamebackend.player.dto;

import com.assignment.gamebackend.player.entity.Platform;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerResponse {
    private Long id;
    private String username;
    private Platform platform;
    private String country;
    private LocalDateTime createdAt;
}
