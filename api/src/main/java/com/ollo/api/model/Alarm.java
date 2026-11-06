package com.ollo.api.model;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


/** Alarma de proceso: representa cada cruce de un límite por un sensor. */
@Entity
@Table(name = "alarm")
public class Alarm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "acknowledged_by")
    private AppUser acknowledgedBy;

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

    @Column(name = "raised_at", nullable = false)
    private Instant raisedAt;

    @Column(name = "cleared_at")
    private Instant clearedAt;

    @Column(name = "acknowledged_at")
    private Instant acknowledgedAt;

    @Column(name = "ack_comment")
    private String ackComment;

    protected Alarm() {
    }

    public Alarm(Sensor sensor, LimitType limitType, AlarmPriority priority, String message, BigDecimal limitValue, BigDecimal triggerValue, String ackComment, Instant acknowledgedAt, Instant clearedAt, Instant raisedAt, AppUser acknowledgedBy) {
        this.sensor = sensor;
        this.limitType = limitType;
        this.priority = priority;
        this.message = message;
        this.limitValue = limitValue;
        this.triggerValue = triggerValue;
        this.ackComment = ackComment;
        this.acknowledgedAt = acknowledgedAt;
        this.clearedAt = clearedAt;
        this.raisedAt = raisedAt;
        this.acknowledgedBy = acknowledgedBy;
    }

    public Alarm(Sensor sensor, LimitType limitType, AlarmPriority priority, String message, BigDecimal triggerValue,
            BigDecimal limitValue, Instant raisedAt) {
        this.sensor = sensor;
        this.limitType = limitType;
        this.priority = priority;
        this.message = message;
        this.triggerValue = triggerValue;
        this.limitValue = limitValue;
        this.raisedAt = raisedAt;
    }

    public Long getId() {
        return id;
    }

    public Sensor getSensor() {
        return sensor;
    }

    public AppUser getAcknowledgedBy() {
        return acknowledgedBy;
    }

    public LimitType getLimitType() {
        return limitType;
    }

    public AlarmPriority getPriority() {
        return priority;
    }

    public String getMessage() {
        return message;
    }

    public BigDecimal getTriggerValue() {
        return triggerValue;
    }

    public BigDecimal getLimitValue() {
        return limitValue;
    }

    public Instant getRaisedAt() {
        return raisedAt;
    }

    public Instant getClearedAt() {
        return clearedAt;
    }

    public Instant getAcknowledgedAt() {
        return acknowledgedAt;
    }

    public String getAckComment() {
        return ackComment;
    }

    public void clear(Instant moment) {
        if (this.clearedAt == null) {
            this.clearedAt = moment;
        }
    }

    public void acknowledge(AppUser user, Instant moment, String comment) {
        if (this.acknowledgedAt == null) {
            this.acknowledgedAt = moment;
            this.acknowledgedBy = user;
            this.ackComment = comment;
        }
    }
}
