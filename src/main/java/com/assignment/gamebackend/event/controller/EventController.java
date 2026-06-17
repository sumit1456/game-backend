package com.assignment.gamebackend.event.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.event.dto.CreateEventRequest;
import com.assignment.gamebackend.event.dto.EventResponse;
import com.assignment.gamebackend.event.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@Validated
@Tag(name = "Event Management", description = "Endpoints for scheduling and listing in-game events")
public class EventController {

    private final EventService eventService;

    @PostMapping
    @Operation(summary = "Schedule a new event",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Event details with JSON configuration",
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Tournament Event",
                                    summary = "Create a tournament event with eligibility requirements",
                                    value = """
                                            {
                                              "name": "Winter Championship",
                                              "startTime": "2026-12-01T00:00:00",
                                              "endTime": "2026-12-31T23:59:59",
                                              "configuration": {
                                                "rewardCoins": 2000,
                                                "rewardGems": 100,
                                                "minLevel": 15,
                                                "eventType": "TOURNAMENT",
                                                "rewardDescription": "Top 50 players win 2000 gems"
                                              }
                                            }
                                            """
                            )
                    )
            ))
    public ResponseEntity<ApiResponse<EventResponse>> createEvent(@Valid @RequestBody CreateEventRequest request) {
        EventResponse response = eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Event scheduled successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing event")
    public ResponseEntity<ApiResponse<EventResponse>> updateEvent(
            @PathVariable @Min(value = 1, message = "Event ID must be at least 1") Long id,
            @Valid @RequestBody CreateEventRequest request) {
        EventResponse response = eventService.updateEvent(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Event updated successfully"));
    }

    @GetMapping("/active")
    @Operation(summary = "Get list of currently active events")
    public ResponseEntity<ApiResponse<List<EventResponse>>> getActiveEvents() {
        List<EventResponse> response = eventService.getActiveEvents();
        return ResponseEntity.ok(ApiResponse.success(response, "Active events retrieved successfully"));
    }
}
