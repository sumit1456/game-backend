-- Database: game_backend
-- PostgreSQL | 17+

-- Performance indexes for common query patterns

-- Player lookups
CREATE INDEX idx_players_device_id ON players(device_id);

-- Progress lookup by player
CREATE INDEX idx_player_progress_player_id ON player_progress(player_id);

-- Score queries: leaderboard by game + player
CREATE INDEX idx_scores_game_id ON scores(game_id);
CREATE INDEX idx_scores_player_id ON scores(player_id);
CREATE INDEX idx_scores_game_player ON scores(game_id, player_id);

-- Leaderboard aggregation: MAX(score) per player per game
CREATE INDEX idx_scores_game_player_score ON scores(game_id, player_id, score DESC);

-- Event active window queries
CREATE INDEX idx_events_start_end ON events(start_time, end_time);
