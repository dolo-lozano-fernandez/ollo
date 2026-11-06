package com.ollo.api.model;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.Immutable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Vista {@code v_pending_alarm}: alarmas que el operador debe ver en pantalla. */
@Entity
@Immutable
@Table(name = "v_pending_alarm")
public class PendingAlarm {

    @Id
    private Long id;

    @Column(name = "tag", nullable = false)
    private String tag;

    @Column(name = "sensor_name", nullable = false)
    private String sensorName;

    @Enumerated(EnumType.STRING)
    @Column(name = "limit_type", nullable = false)
    private LimitType limitType;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private AlarmPriority priority;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "trigger_value", nullable = false, precision = 10, scale = 3)
    private BigDecimal triggerValue;

    @Column(name = "limit_value", nullable = false, precision = 10, scale = 3)
    private BigDecimal limitValue;

    @Column(name = "unit", nullable = false)
    private String unit;

    @Column(name = "raised_at", nullable = false)
    private Instant raisedAt;

    @Column(name = "cleared_at")
    private Instant clearedAt;

    @Column(name = "acknowledged_at")
    private Instant acknowledgedAt;

    @Column(name = "state", nullable = false)
    private String state;

    protected PendingAlarm() {
    }

    public Long getId() { return id; }
    public String getTag() { return tag; }
    public String getSensorName() { return sensorName; }
    public LimitType getLimitType() { return limitType; }
    public AlarmPriority getPriority() { return priority; }
    public String getMessage() { return message; }
    public BigDecimal getTriggerValue() { return triggerValue; }
    public BigDecimal getLimitValue() { return limitValue; }
    public String getUnit() { return unit; }
    public Instant getRaisedAt() { return raisedAt; }
    public Instant getClearedAt() { return clearedAt; }
    public Instant getAcknowledgedAt() { return acknowledgedAt; }
    public String getState() { return state; }
}