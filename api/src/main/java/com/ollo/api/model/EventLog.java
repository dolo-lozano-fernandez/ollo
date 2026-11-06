package com.ollo.api.model;

import jakarta.persistence.*;
import java.time.Instant;


/** Entrada del registro de auditoría: quién hizo qué y cuándo en el sistema. */
@Entity
@Table(name = "event_log")
public class EventLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "occurred_at", nullable = false)
    private Instant occurredAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private EventType eventType;

    @Column(name = "description", nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_id")
    private Device device;

    protected EventLog() {
    }

      public EventLog(Instant occurredAt, EventType eventType, String description, AppUser user, Device device) {
        this.occurredAt = occurredAt;
        this.eventType = eventType;
        this.description = description;
        this.user = user;
        this.device = device;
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

    public AppUser getUser() {
        return user;
    }

    public Device getDevice() {
        return device;
    }
}