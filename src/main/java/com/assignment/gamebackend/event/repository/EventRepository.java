package com.assignment.gamebackend.event.repository;

import com.assignment.gamebackend.event.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    @Query("SELECT e FROM Event e WHERE e.startTime <= :now AND e.endTime >= :now")
    List<Event> findActiveEvents(@Param("now") LocalDateTime now);
}
