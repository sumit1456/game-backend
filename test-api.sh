#!/bin/bash

BASE_URL="http://localhost:8080"

echo "=== Game Backend API Test Script ==="
echo ""

# 1. Register Players
echo "1. Registering players..."
curl -s -X POST "$BASE_URL/api/players" \
  -H "Content-Type: application/json" \
  -d '{"username":"mike","deviceId":"dev-test-001","platform":"ANDROID","country":"India"}' | python3 -m json.tool 2>/dev/null || echo "(install python3 for pretty output)"

curl -s -X POST "$BASE_URL/api/players" \
  -H "Content-Type: application/json" \
  -d '{"username":"sarah","deviceId":"dev-test-002","platform":"IOS","country":"USA"}' | python3 -m json.tool 2>/dev/null

curl -s -X POST "$BASE_URL/api/players" \
  -H "Content-Type: application/json" \
  -d '{"username":"tom","deviceId":"dev-test-003","platform":"WEB","country":"UK"}' | python3 -m json.tool 2>/dev/null

echo ""

# 2. Duplicate player test (should return 409)
echo "2. Testing duplicate registration (expect 409)..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST "$BASE_URL/api/players" \
  -H "Content-Type: application/json" \
  -d '{"username":"mike","deviceId":"dev-test-001","platform":"ANDROID","country":"India"}'

echo ""

# 3. Get player by ID
echo "3. Get player by ID..."
curl -s "$BASE_URL/api/players/11" | python3 -m json.tool 2>/dev/null

echo ""

# 4. Get player by device ID
echo "4. Get player by device ID..."
curl -s "$BASE_URL/api/players/device/dev-test-002" | python3 -m json.tool 2>/dev/null

echo ""

# 5. Update player
echo "5. Updating player..."
curl -s -X PUT "$BASE_URL/api/players/11" \
  -H "Content-Type: application/json" \
  -d '{"username":"mike_updated","platform":"IOS","country":"Canada"}' | python3 -m json.tool 2>/dev/null

echo ""

# 6. Save progress
echo "6. Saving progress..."
curl -s -X POST "$BASE_URL/api/players/11/progress" \
  -H "Content-Type: application/json" \
  -d '{"level":25,"rank":7,"gold":45000,"cash":15000,"gems":2000,"rewardsCollected":30}' | python3 -m json.tool 2>/dev/null

echo ""

# 7. Get progress
echo "7. Getting progress..."
curl -s "$BASE_URL/api/players/11/progress" | python3 -m json.tool 2>/dev/null

echo ""

# 8. Submit scores
echo "8. Submitting scores..."
curl -s -X POST "$BASE_URL/api/scores" \
  -H "Content-Type: application/json" \
  -d '{"playerId":11,"gameId":1,"score":15000}' | python3 -m json.tool 2>/dev/null

curl -s -X POST "$BASE_URL/api/scores" \
  -H "Content-Type: application/json" \
  -d '{"playerId":12,"gameId":1,"score":12500}' | python3 -m json.tool 2>/dev/null

curl -s -X POST "$BASE_URL/api/scores" \
  -H "Content-Type: application/json" \
  -d '{"playerId":13,"gameId":1,"score":11000}' | python3 -m json.tool 2>/dev/null

echo ""

# 9. Get leaderboard (top 5 global)
echo "9. Leaderboard - Top 5 Global..."
curl -s "$BASE_URL/api/leaderboards/games/1?topX=5" | python3 -m json.tool 2>/dev/null

echo ""

# 10. Get leaderboard by country
echo "10. Leaderboard - Top 3 by Country (India)..."
curl -s "$BASE_URL/api/leaderboards/games/1?topX=3&country=India" | python3 -m json.tool 2>/dev/null

echo ""

# 11. Schedule event
echo "11. Scheduling event..."
curl -s -X POST "$BASE_URL/api/events" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Tournament",
    "startTime": "2026-06-17T00:00:00",
    "endTime": "2026-06-30T23:59:59",
    "configuration": {
      "rewardCoins": 1000,
      "rewardGems": 50,
      "minLevel": 5,
      "eventType": "TOURNAMENT",
      "rewardDescription": "Test event rewards"
    }
  }' | python3 -m json.tool 2>/dev/null

echo ""

# 12. Get active events
echo "12. Getting active events..."
curl -s "$BASE_URL/api/events/active" | python3 -m json.tool 2>/dev/null

echo ""

# 13. Validation test (expect 400)
echo "13. Validation test - missing fields (expect 400)..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST "$BASE_URL/api/players" \
  -H "Content-Type: application/json" \
  -d '{"username":"","deviceId":"","platform":"ANDROID"}'

echo ""
echo "=== All tests completed ==="
