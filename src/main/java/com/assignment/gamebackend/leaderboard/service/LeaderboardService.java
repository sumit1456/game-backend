package com.assignment.gamebackend.leaderboard.service;

import com.assignment.gamebackend.leaderboard.dto.LeaderboardResponse;
import com.assignment.gamebackend.leaderboard.dto.LeaderboardResponse.LeaderboardEntry;
import com.assignment.gamebackend.score.repository.ScoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaderboardService {

    private final ScoreRepository scoreRepository;

    @Transactional(readOnly = true)
    public LeaderboardResponse getLeaderboard(Long gameId, String country) {
        List<Object[]> rawResults;
        if (country == null || country.trim().isEmpty()) {
            rawResults = scoreRepository.findHighScoresByGameId(gameId);
        } else {
            rawResults = scoreRepository.findHighScoresByGameIdAndCountry(gameId, country);
        }

        List<LeaderboardEntry> entries = new ArrayList<>();
        int rank = 1;
        for (Object[] row : rawResults) {
            Long playerId = (Long) row[0];
            String username = (String) row[1];
            String playerCountry = (String) row[2];
            Long score = (Long) row[3];

            entries.add(LeaderboardEntry.builder()
                    .rank(rank++)
                    .playerId(playerId)
                    .username(username)
                    .score(score)
                    .country(playerCountry)
                    .build());
        }

        return LeaderboardResponse.builder()
                .gameId(gameId)
                .entries(entries)
                .build();
    }
}
