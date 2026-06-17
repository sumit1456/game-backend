package com.assignment.gamebackend.leaderboard.service;

import com.assignment.gamebackend.leaderboard.dto.LeaderboardResponse;
import com.assignment.gamebackend.leaderboard.dto.LeaderboardResponse.LeaderboardEntry;
import com.assignment.gamebackend.score.dto.HighScoreEntry;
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
    public LeaderboardResponse getLeaderboard(Long gameId, int topX, String country) {
        List<HighScoreEntry> rawResults;
        if (country == null || country.trim().isEmpty()) {
            rawResults = scoreRepository.findHighScoresByGameId(gameId, topX);
        } else {
            rawResults = scoreRepository.findHighScoresByGameIdAndCountry(gameId, country, topX);
        }

        List<LeaderboardEntry> entries = new ArrayList<>();
        int rank = 1;
        for (HighScoreEntry row : rawResults) {
            entries.add(LeaderboardEntry.builder()
                    .rank(rank++)
                    .playerId(row.getPlayerId())
                    .username(row.getUsername())
                    .score(row.getMaxScore())
                    .country(row.getCountry())
                    .build());
        }

        return LeaderboardResponse.builder()
                .gameId(gameId)
                .entries(entries)
                .build();
    }
}
