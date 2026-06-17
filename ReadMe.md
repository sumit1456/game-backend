# Game Backend API

A RESTful backend service for managing players, progress, scores, leaderboards, and in-game events.

## Requirements

| Component | Version |
|---|---|
| Java | 21+ |
| PostgreSQL | 17+ | db name - game_backend
| Gradle | 8.14+ (wrapper included) |
| Spring Boot | 3.5.15 |

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Validation
- PostgreSQL Driver
- Flyway (DB migrations)
- SpringDoc OpenAPI (Swagger UI)
- Spring Dotenv (`.env` file support)
- Lombok

## Setup

### Method 1: Manual Setup

**Prerequisites:** Java 21+, PostgreSQL 17+

1. Create the database:

```sql
CREATE DATABASE game_backend;
```

> **Note:** Flyway handles all schema creation and migrations automatically on application startup. Just create an empty database — no need to run SQL files manually.

2. Configure connection in `.env` at project root:

```env
DB_URL=jdbc:postgresql://localhost:5432/game_backend
DB_USERNAME=postgres
DB_PASSWORD=your_password
```

> The app uses `spring-dotenv` to auto-load the `.env` file. You can also set these as system environment variables instead.

3. Run:

```bash
./gradlew bootRun
```

### Method 2: Docker Setup (Recommended)

**Prerequisites:** Docker, Docker Compose

1. Clone the repository:

```bash
git clone https://github.com/sumit1456/game-backend.git
cd game-backend
```

2. Start everything:

```bash
docker compose up --build
```

This automatically:
- Pulls PostgreSQL 17
- Creates the `game_backend` database
- Builds the JAR with Java 21
- Runs the application on port 8080
- Flyway creates schema + seed data

### Access Swagger UI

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

## Testing the JAR

### Option 1: Swagger UI (Built-in)

Once the app is running, open: http://localhost:8080/swagger-ui.html

- All endpoints are documented with pre-filled example values
- Click "Try it out" → edit values → Execute
- No additional tools needed

### Option 2: Postman (Industry Standard)

1. Import the API collection manually or from Swagger:
   - Open Swagger UI → click the `API` top-right link → download OpenAPI JSON
   - Postman → Import → paste the JSON URL
2. All endpoints with examples are auto-imported
3. Save as a collection for repeatable testing

### Option 3: cURL

```bash
# Register a player
curl -X POST http://localhost:8080/api/players \
  -H "Content-Type: application/json" \
  -d '{"username":"alice","deviceId":"dev-001","platform":"ANDROID","country":"India"}'

# Submit a score
curl -X POST http://localhost:8080/api/scores \
  -H "Content-Type: application/json" \
  -d '{"playerId":1,"gameId":1,"score":9500}'

# Get leaderboard
curl http://localhost:8080/api/leaderboards/games/1?topX=5
```

## Database Schema

- **players** — Player profiles (device ID, platform, country)
- **player_progress** — Level, rank, currencies (gold, cash, gems)
- **scores** — Score submissions per game
- **events** — Scheduled events with JSON configuration

## Running Tests

```bash
./gradlew test
```

## Building & Sharing the JAR

```bash
./gradlew bootJar
```

Output: `build/libs/game-backend-0.0.1-SNAPSHOT.jar`

The JAR is standalone — no Gradle or source code needed to run it. Just need Java 21+ and PostgreSQL:

```bash
# Set your DB credentials
export DB_URL=jdbc:postgresql://localhost:5432/game_backend
export DB_USERNAME=postgres
export DB_PASSWORD=your_password

java -jar game-backend-0.0.1-SNAPSHOT.jar
```

Or create a `.env` file next to the JAR with the same variables — `spring-dotenv` will auto-load it.

## Project Structure

```
src/main/java/com/assignment/gamebackend/
├── common/
│   ├── config/        — OpenAPI/Swagger config, Jackson config
│   ├── exception/     — Global exception handler
│   └── response/      — Generic API response wrapper
├── player/            — Player registration & profile
├── progress/          — Player progress tracking
├── score/             — Score submissions
├── leaderboard/       — Leaderboard rankings
└── event/             — In-game event scheduling
```
