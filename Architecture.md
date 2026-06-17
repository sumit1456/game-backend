# Architecture

## Project Structure

```
src/main/java/com/assignment/gamebackend/
├── common/
│   ├── config/                  — OpenAPI/Swagger configuration
│   ├── exception/               — Global exception handler + custom exceptions
│   │   ├── GlobalExceptionHandler.java
│   │   ├── ResourceNotFoundException.java
│   │   └── DuplicateResourceException.java
│   └── response/
│       └── ApiResponse.java     — Generic API response wrapper
├── player/
│   ├── entity/Player.java
│   ├── entity/Platform.java     — Enum: ANDROID, IOS, WEB
│   ├── dto/CreatePlayerRequest.java
│   ├── dto/UpdatePlayerRequest.java
│   ├── dto/PlayerResponse.java
│   ├── mapper/PlayerMapper.java
│   ├── repository/PlayerRepository.java
│   ├── service/PlayerService.java
│   └── controller/PlayerController.java
├── progress/
│   ├── entity/PlayerProgress.java
│   ├── dto/SaveProgressRequest.java
│   ├── dto/ProgressResponse.java
│   ├── repository/ProgressRepository.java
│   ├── service/ProgressService.java
│   └── controller/ProgressController.java
├── score/
│   ├── entity/Score.java
│   ├── dto/SubmitScoreRequest.java
│   ├── dto/SubmitScoreResponse.java
│   ├── dto/HighScoreEntry.java  — DTO projection for leaderboard queries
│   ├── repository/ScoreRepository.java
│   ├── service/ScoreService.java
│   └── controller/ScoreController.java
├── leaderboard/
│   ├── dto/LeaderboardResponse.java
│   ├── service/LeaderboardService.java
│   └── controller/LeaderboardController.java
└── event/
    ├── entity/Event.java
    ├── dto/CreateEventRequest.java
    ├── dto/EventResponse.java
    ├── repository/EventRepository.java
    ├── service/EventService.java
    └── controller/EventController.java
```

## Entities & Fields

### Player
| Field | Type | Constraints |
|---|---|---|
| id | Long | PK, auto-generated |
| username | String(100) | NOT NULL, UNIQUE |
| deviceId | String(255) | NOT NULL, UNIQUE |
| platform | Enum(ANDROID, IOS, WEB) | NOT NULL |
| country | String(100) | Optional |
| createdAt | LocalDateTime | Auto-set on persist |

### PlayerProgress
| Field | Type | Constraints |
|---|---|---|
| id | Long | PK, auto-generated |
| player | Player | FK, one-to-one, NOT NULL |
| level | Integer | NOT NULL, default 1 |
| rank | Integer | NOT NULL, default 0 |
| gold | Long | NOT NULL, default 0 |
| cash | Long | NOT NULL, default 0 |
| gems | Long | NOT NULL, default 0 |
| rewardsCollected | Integer | NOT NULL, default 0 |
| lastActive | LocalDateTime | Auto-updated on persist/update |

### Score
| Field | Type | Constraints |
|---|---|---|
| id | Long | PK, auto-generated |
| player | Player | FK, many-to-one, NOT NULL |
| gameId | Long | NOT NULL |
| score | Long | NOT NULL |
| createdAt | LocalDateTime | Auto-set on persist |

### Event
| Field | Type | Constraints |
|---|---|---|
| id | Long | PK, auto-generated |
| name | String(255) | NOT NULL, UNIQUE |
| startTime | LocalDateTime | NOT NULL |
| endTime | LocalDateTime | NOT NULL |
| configuration | Map<String, Object> | JSONB column |

## Relationships

```
Player (1) ──── (1) PlayerProgress
Player (1) ──── (N) Score
Event  (independent, no FK to Player)
```

- **Player → PlayerProgress:** One-to-one, auto-created on registration via Spring EventListener
- **Player → Score:** One-to-many, append-only scores per game
- **Event:** Independent entity with JSON configuration
