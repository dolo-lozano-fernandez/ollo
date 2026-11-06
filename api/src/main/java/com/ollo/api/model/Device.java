package com.ollo.api.model;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Dispositivo de campo (ESP32 o simulador) que publica lecturas por MQTT. */
@Entity
@Table(name = "device")
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToMany(mappedBy = "device")
    private List<Sensor> sensors= new ArrayList<>();
    @Column(nullable = false, length = 50)
    private String code;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(length = 100)
    private String location;
    @Column(length = 255)
    private String description;
    @Column(nullable = false)
    private boolean online;
    @Column(name = "last_seen_at")
    private Instant lastSeenAt;
    @Column(nullable = false)
    private boolean active;
    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private Instant createdAt;


    protected Device() {
        // Required by JPA
    }

    public List<Sensor> getSensors() {
        return Collections.unmodifiableList(sensors);
    }

    public Integer getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public boolean isOnline() {
        return online;
    }

    public Instant getLastSeenAt() {
        return lastSeenAt;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }


    public void markSeen(Instant seenAt){
        this.online = true;
        this.lastSeenAt = seenAt;
    }
}
