com.assignment.gamebackend

├── common
│   ├── exception
│   │   ├── GlobalExceptionHandler
│   │   ├── ResourceNotFoundException
│   │   └── DuplicateResourceException
│   │
│   ├── response
│   │   └── ApiResponse
│   │
│   └── config
│       └── OpenApiConfig
│
├── player
│   ├── controller
│   │   └── PlayerController
│   │
│   ├── service
│   │   └── PlayerService
│   │
│   ├── repository
│   │   └── PlayerRepository
│   │
│   ├── entity
│   │   └── Player
│   │
│   ├── dto
│   │   ├── CreatePlayerRequest
│   │   └── PlayerResponse
│   │
│   └── mapper
│       └── PlayerMapper
│
├── progress
│   ├── controller
│   │   └── ProgressController
│   │
│   ├── service
│   │   └── ProgressService
│   │
│   ├── repository
│   │   └── ProgressRepository
│   │
│   ├── entity
│   │   └── PlayerProgress
│   │
│   └── dto
│       ├── SaveProgressRequest
│       └── ProgressResponse
│
├── score
│   ├── controller
│   │   └── ScoreController
│   │
│   ├── service
│   │   └── ScoreService
│   │
│   ├── repository
│   │   └── ScoreRepository
│   │
│   ├── entity
│   │   └── Score
│   │
│   └── dto
│       └── SubmitScoreRequest
│
├── leaderboard
│   ├── controller
│   │   └── LeaderboardController
│   │
│   ├── service
│   │   └── LeaderboardService
│   │
│   └── dto
│       └── LeaderboardResponse
│
├── event
│   ├── controller
│   │   └── EventController
│   │
│   ├── service
│   │   └── EventService
│   │
│   ├── repository
│   │   └── EventRepository
│   │
│   ├── entity
│   │   └── Event
│   │
│   └── dto
│       ├── CreateEventRequest
│       └── EventResponse
│
└── GameBackendApplication

Player
id
username
deviceId
platform
country
createdAt

PlayerProgress
id
playerId
level
rank
gold
cash
gems
rewardsCollected
lastActive
@OneToOne
private Player player;



Score
id
playerId
gameId
score
createdAt

@ManyToOne
private Player player;


Event
id
name
startTime
endTime
rewardDescription

Player
   |
   | 1 : 1
   |
PlayerProgress


Player
   |
   | 1 : N
   |
Score


Event

(Independent)

implementation 'org.flywaydb:flyway-core'
db/migration

V1__create_players.sql
V2__create_player_progress.sql
V3__create_scores.sql
V4__create_events.sql


and also database/schema.sql

