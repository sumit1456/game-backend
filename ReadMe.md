# Game Backend API

A RESTful backend service for managing players, progress, scores, leaderboards, and in-game events.

## Requirements

| Component | Version |
|---|---|
| Java | 21+ |
| PostgreSQL | 17+ |
| Gradle | 8.14+ (wrapper included) |
| Spring Boot | 3.5.15 |

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Validation
- PostgreSQL Driver
- Flyway (DB migrations)
- SpringDoc OpenAPI (Swagger UI)
- Lombok

## Setup

### 1. Create Database

```sql
CREATE DATABASE game_backend;
```

> **Note:** Flyway handles all schema creation and migrations automatically on application startup. Just create an empty database — no need to run SQL files manually.

### 2. Configure Connection

Edit `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/game_backend
    username: postgres
    password: your_password
```

### 3. Run the Application

```bash
./gradlew bootRun
```

### 4. Access Swagger UI

Open browser: http://localhost:8080/swagger-ui.html

## API Endpoints

### Player Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/players` | Register a new player |
| PUT | `/api/players/{id}` | Update player details |
| GET | `/api/players/{id}` | Get player by ID |
| GET | `/api/players/device/{deviceId}` | Get player by device ID |

### Player Progress

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/players/{playerId}/progress` | Save/update progress |
| GET | `/api/players/{playerId}/progress` | Get player progress |

### Score Submission

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/scores` | Submit a score |

### Leaderboard

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/leaderboards/games/{gameId}?topX=10&country=India` | Get top players |

### Event Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/events` | Schedule a new event |
| PUT | `/api/events/{id}` | Update an event |
| GET | `/api/events/active` | Get currently active events |

## Database Schema

- **players** — Player profiles (device ID, platform, country)
- **player_progress** — Level, rank, currencies (gold, cash, gems)
- **scores** — Score submissions per game
- **events** — Scheduled events with JSON configuration

## Running Tests

```bash
./gradlew test
```

## Building the JAR

```bash
./gradlew bootJar
```

Output: `build/libs/game-backend-0.0.1-SNAPSHOT.jar`

```bash
java -jar build/libs/game-backend-0.0.1-SNAPSHOT.jar
```

## Project Structure

```
src/main/java/com/assignment/gamebackend/
├── common/
│   ├── config/        — OpenAPI/Swagger config
│   ├── exception/     — Global exception handler
│   └── response/      — Generic API response wrapper
├── player/            — Player registration & profile
├── progress/          — Player progress tracking
├── score/             — Score submissions
├── leaderboard/       — Leaderboard rankings
└── event/             — In-game event scheduling
```
