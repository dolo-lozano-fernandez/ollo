package com.ollo.api.dto;

import com.ollo.api.model.EventType;
import java.time.Instant;


/** DTO de salida de una entrada del registro de auditoría. */
public class EventLogResponseDto {

    private Long id;
    private Instant occurredAt;
    private EventType eventType;
    private String description;
    private String username;
    private String deviceName;

     public EventLogResponseDto(Long id, Instant occurredAt, EventType eventType,
                               String description, String username, String deviceName) {
        this.id = id;
        this.occurredAt = occurredAt;
        this.eventType = eventType;
        this.description = description;
        this.username = username;
        this.deviceName = deviceName;
    }

    public Long getId() {
        return id;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public EventType getEventType() {
        return eventType;
    }

    public String getDescription() {
        return description;
    }

    public String getUsername() {
        return username;
    }

    public String getDeviceName() {
        return deviceName;
    }
}