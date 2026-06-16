CREATE TABLE players (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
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
    name VARCHAR(255) NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    reward_description TEXT
);
