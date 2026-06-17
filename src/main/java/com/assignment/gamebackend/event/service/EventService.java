package com.assignment.gamebackend.event.service;

import com.assignment.gamebackend.common.exception.DuplicateResourceException;
import com.assignment.gamebackend.common.exception.ResourceNotFoundException;
import com.assignment.gamebackend.event.dto.CreateEventRequest;
import com.assignment.gamebackend.event.dto.EventResponse;
import com.assignment.gamebackend.event.entity.Event;
import com.assignment.gamebackend.event.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for scheduling, updating, and querying active in-game events.
 */
@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    /** Schedules a new event. startTime must be before endTime. */
    @Transactional
    public EventResponse createEvent(CreateEventRequest request) {
        try {
            Event event = Event.builder()
                    .name(request.getName())
                    .startTime(request.getStartTime())
                    .endTime(request.getEndTime())
                    .configuration(request.getConfiguration())
                    .build();
            Event saved = eventRepository.save(event);
            return mapToResponse(saved);
        } catch (org.springframework.dao.DataIntegrityViolationException ex) {
            throw new DuplicateResourceException("Event with name '" + request.getName() + "' already exists");
        }
    }

    /** Updates an existing event's details. */
    @Transactional
    public EventResponse updateEvent(Long id, CreateEventRequest request) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));

        event.setName(request.getName());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setConfiguration(request.getConfiguration());

        Event updated = eventRepository.save(event);
        return mapToResponse(updated);
    }

    /** Returns events where startTime <= now <= endTime. */
    @Transactional(readOnly = true)
    public List<EventResponse> getActiveEvents() {
        LocalDateTime now = LocalDateTime.now();
        return eventRepository.findActiveEvents(now).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private EventResponse mapToResponse(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .name(event.getName())
                .startTime(event.getStartTime())
                .endTime(event.getEndTime())
                .configuration(event.getConfiguration())
                .build();
    }
}
