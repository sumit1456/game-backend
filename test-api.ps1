$BASE_URL = "http://localhost:8080"

Write-Host "=== Game Backend API Test Script ===" -ForegroundColor Cyan
Write-Host ""

# 1. Register Players
Write-Host "1. Registering players..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/players" -Method POST -ContentType "application/json" `
  -Body '{"username":"mike","deviceId":"dev-test-001","platform":"ANDROID","country":"India"}' | ConvertTo-Json -Depth 5

Invoke-RestMethod -Uri "$BASE_URL/api/players" -Method POST -ContentType "application/json" `
  -Body '{"username":"sarah","deviceId":"dev-test-002","platform":"IOS","country":"USA"}' | ConvertTo-Json -Depth 5

Invoke-RestMethod -Uri "$BASE_URL/api/players" -Method POST -ContentType "application/json" `
  -Body '{"username":"tom","deviceId":"dev-test-003","platform":"WEB","country":"UK"}' | ConvertTo-Json -Depth 5

Write-Host ""

# 2. Duplicate player test (should return 409)
Write-Host "2. Testing duplicate registration (expect 409)..." -ForegroundColor Yellow
try {
    Invoke-RestMethod -Uri "$BASE_URL/api/players" -Method POST -ContentType "application/json" `
      -Body '{"username":"mike","deviceId":"dev-test-001","platform":"ANDROID","country":"India"}'
} catch {
    Write-Host "HTTP Status: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
}

Write-Host ""

# 3. Get player by ID
Write-Host "3. Get player by ID..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/players/11" | ConvertTo-Json -Depth 5

Write-Host ""

# 4. Get player by device ID
Write-Host "4. Get player by device ID..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/players/device/dev-test-002" | ConvertTo-Json -Depth 5

Write-Host ""

# 5. Update player
Write-Host "5. Updating player..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/players/11" -Method PUT -ContentType "application/json" `
  -Body '{"username":"mike_updated","platform":"IOS","country":"Canada"}' | ConvertTo-Json -Depth 5

Write-Host ""

# 6. Save progress
Write-Host "6. Saving progress..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/players/11/progress" -Method POST -ContentType "application/json" `
  -Body '{"level":25,"rank":7,"gold":45000,"cash":15000,"gems":2000,"rewardsCollected":30}' | ConvertTo-Json -Depth 5

Write-Host ""

# 7. Get progress
Write-Host "7. Getting progress..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/players/11/progress" | ConvertTo-Json -Depth 5

Write-Host ""

# 8. Submit scores
Write-Host "8. Submitting scores..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/scores" -Method POST -ContentType "application/json" `
  -Body '{"playerId":11,"gameId":1,"score":15000}' | ConvertTo-Json -Depth 5

Invoke-RestMethod -Uri "$BASE_URL/api/scores" -Method POST -ContentType "application/json" `
  -Body '{"playerId":12,"gameId":1,"score":12500}' | ConvertTo-Json -Depth 5

Invoke-RestMethod -Uri "$BASE_URL/api/scores" -Method POST -ContentType "application/json" `
  -Body '{"playerId":13,"gameId":1,"score":11000}' | ConvertTo-Json -Depth 5

Write-Host ""

# 9. Get leaderboard (top 5 global)
Write-Host "9. Leaderboard - Top 5 Global..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/leaderboards/games/1?topX=5" | ConvertTo-Json -Depth 5

Write-Host ""

# 10. Get leaderboard by country
Write-Host "10. Leaderboard - Top 3 by Country (India)..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/leaderboards/games/1?topX=3&country=India" | ConvertTo-Json -Depth 5

Write-Host ""

# 11. Schedule event
Write-Host "11. Scheduling event..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/events" -Method POST -ContentType "application/json" `
  -Body '{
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
  }' | ConvertTo-Json -Depth 5

Write-Host ""

# 12. Get active events
Write-Host "12. Getting active events..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/events/active" | ConvertTo-Json -Depth 5

Write-Host ""

# 13. Update event
Write-Host "13. Updating event..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "$BASE_URL/api/events/1" -Method PUT -ContentType "application/json" `
  -Body '{
    "name": "Updated Tournament",
    "startTime": "2026-06-17T00:00:00",
    "endTime": "2026-07-15T23:59:59",
    "configuration": {
      "rewardCoins": 2000,
      "rewardGems": 100,
      "minLevel": 10,
      "eventType": "TOURNAMENT",
      "rewardDescription": "Updated event rewards"
    }
  }' | ConvertTo-Json -Depth 5

Write-Host ""

# 14. Validation test (expect 400)
Write-Host "14. Validation test - missing fields (expect 400)..." -ForegroundColor Yellow
try {
    Invoke-RestMethod -Uri "$BASE_URL/api/players" -Method POST -ContentType "application/json" `
      -Body '{"username":"","deviceId":"","platform":"ANDROID"}'
} catch {
    Write-Host "HTTP Status: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
}

Write-Host ""
Write-Host "=== All tests completed ===" -ForegroundColor Cyan
