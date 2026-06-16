package com.assignment.gamebackend.player.repository;

import com.assignment.gamebackend.player.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findByDeviceId(String deviceId);
}
