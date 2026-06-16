package com.assignment.gamebackend.event.controller;

import com.assignment.gamebackend.common.response.ApiResponse;
import com.assignment.gamebackend.event.dto.CreateEventRequest;
import com.assignment.gamebackend.event.dto.EventResponse;
import com.assignment.gamebackend.event.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@Tag(name = "Event Management", description = "Endpoints for scheduling and listing in-game events")
public class EventController {

    private final EventService eventService;

    @PostMapping
    @Operation(summary = "Create/Schedule a new event")
    public ResponseEntity<ApiResponse<EventResponse>> createEvent(@Valid @RequestBody CreateEventRequest request) {
        EventResponse response = eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Event scheduled successfully"));
    }

    @GetMapping
    @Operation(summary = "Get list of all scheduled events")
    public ResponseEntity<ApiResponse<List<EventResponse>>> getAllEvents() {
        List<EventResponse> response = eventService.getAllEvents();
        return ResponseEntity.ok(ApiResponse.success(response, "Events retrieved successfully"));
    }

    @GetMapping("/active")
    @Operation(summary = "Get list of currently active events")
    public ResponseEntity<ApiResponse<List<EventResponse>>> getActiveEvents() {
        List<EventResponse> response = eventService.getActiveEvents();
        return ResponseEntity.ok(ApiResponse.success(response, "Active events retrieved successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get event details by ID")
    public ResponseEntity<ApiResponse<EventResponse>> getEventById(@PathVariable Long id) {
        EventResponse response = eventService.getEventById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Event retrieved successfully"));
    }
}
