package com.assignment.gamebackend.progress.entity;

import com.assignment.gamebackend.player.entity.Player;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

/**
 * Tracks a player's in-game progress — level, rank, currency, and rewards.
 * Automatically created with default values when a player registers (via PlayerRegisteredEvent).
 * One-to-one relationship with Player.
 */
@Entity
@Table(name = "player_progress")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false, unique = true)
    private Player player;

    @Column(nullable = false)
    @Builder.Default
    private Integer level = 1;

    @Column(nullable = false)
    @Builder.Default
    private Integer rank = 0;

    @Column(nullable = false)
    @Builder.Default
    private Long gold = 0L;

    @Column(nullable = false)
    @Builder.Default
    private Long cash = 0L;

    @Column(nullable = false)
    @Builder.Default
    private Long gems = 0L;

    @Column(name = "rewards_collected", nullable = false)
    @Builder.Default
    private Integer rewardsCollected = 0;

    @Column(name = "last_active")
    private LocalDateTime lastActive;

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        this.lastActive = LocalDateTime.now();
    }
}
