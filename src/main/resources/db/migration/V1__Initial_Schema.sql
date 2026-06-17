-- Database: game_backend
-- PostgreSQL | 17+

CREATE TABLE players (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    device_id VARCHAR(255) NOT NULL UNIQUE,
    platform VARCHAR(20) NOT NULL,
    country VARCHAR(100),
    created_at TIMESTAMP NOT NULL
);

CREATE TABLE player_progress (
    id BIGSERIAL PRIMARY KEY,
    player_id BIGINT NOT NULL UNIQUE,
    level INTEGER NOT NULL DEFAULT 1,
    rank INTEGER NOT NULL DEFAULT 0,
    gold BIGINT NOT NULL DEFAULT 0,
    cash BIGINT NOT NULL DEFAULT 0,
    gems BIGINT NOT NULL DEFAULT 0,
    rewards_collected INTEGER NOT NULL DEFAULT 0,
    last_active TIMESTAMP,

    CONSTRAINT fk_progress_player
        FOREIGN KEY (player_id)
        REFERENCES players(id)
);

CREATE TABLE scores (
    id BIGSERIAL PRIMARY KEY,
    player_id BIGINT NOT NULL,
    game_id BIGINT NOT NULL,
    score BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_score_player
        FOREIGN KEY (player_id)
        REFERENCES players(id)
);

CREATE TABLE events (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    configuration jsonb
);

-- Seed data: Players
INSERT INTO players (username, device_id, platform, country, created_at) VALUES
('alice', 'dev-001', 'ANDROID', 'India', NOW()),
('bob', 'dev-002', 'IOS', 'USA', NOW()),
('charlie', 'dev-003', 'WEB', 'UK', NOW()),
('diana', 'dev-004', 'ANDROID', 'India', NOW()),
('eve', 'dev-005', 'IOS', 'Japan', NOW()),
('frank', 'dev-006', 'WEB', 'Germany', NOW()),
('grace', 'dev-007', 'ANDROID', 'Brazil', NOW()),
('hank', 'dev-008', 'IOS', 'Canada', NOW()),
('ivy', 'dev-009', 'WEB', 'Australia', NOW()),
('jack', 'dev-010', 'ANDROID', 'India', NOW());

-- Seed data: Player Progress
INSERT INTO player_progress (player_id, level, rank, gold, cash, gems, rewards_collected, last_active) VALUES
(1, 15, 3, 12500, 3200, 450, 12, NOW()),
(2, 12, 5, 8700, 2100, 320, 8, NOW()),
(3, 20, 1, 25000, 8500, 890, 20, NOW()),
(4, 8, 10, 4200, 900, 150, 5, NOW()),
(5, 18, 2, 19800, 6700, 720, 15, NOW()),
(6, 5, 15, 1500, 400, 80, 3, NOW()),
(7, 22, 1, 31000, 9200, 1100, 25, NOW()),
(8, 10, 8, 6300, 1800, 270, 7, NOW()),
(9, 14, 4, 11200, 3500, 410, 11, NOW()),
(10, 7, 12, 3100, 750, 120, 4, NOW());

-- Seed data: Scores
INSERT INTO scores (player_id, game_id, score, created_at) VALUES
(1, 1, 9500, NOW()),
(2, 1, 8700, NOW()),
(3, 1, 8200, NOW()),
(4, 1, 7800, NOW()),
(5, 1, 7500, NOW()),
(1, 2, 12000, NOW()),
(3, 2, 11500, NOW()),
(5, 2, 10800, NOW()),
(7, 2, 9900, NOW()),
(9, 2, 9200, NOW());

-- Seed data: Events
INSERT INTO events (name, start_time, end_time, configuration) VALUES
('Summer Splash', NOW(), NOW() + INTERVAL '7 days', '{"rewardCoins": 500, "rewardGems": 500, "minLevel": 1, "eventType": "PROMOTION", "rewardDescription": "Win 500 gems and exclusive summer skin"}'),
('Weekend Warrior', NOW() - INTERVAL '1 day', NOW() + INTERVAL '2 days', '{"rewardCoins": 200, "rewardGems": 0, "minLevel": 5, "eventType": "CHALLENGE", "rewardDescription": "Double XP and 200 gold bonus"}'),
('Global Tournament', NOW(), NOW() + INTERVAL '30 days', '{"rewardCoins": 0, "rewardGems": 1000, "minLevel": 10, "eventType": "TOURNAMENT", "rewardDescription": "Top 10 players win 1000 gems each"}'),
('Login Streak Reward', NOW() - INTERVAL '3 days', NOW() + INTERVAL '10 days', '{"rewardCoins": 500, "rewardGems": 0, "minLevel": 1, "eventType": "PROMOTION", "rewardDescription": "Login 5 days in a row for 500 cash"}');
