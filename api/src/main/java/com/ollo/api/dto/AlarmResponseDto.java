package com.ollo.api.dto;

import com.ollo.api.model.AlarmPriority;
import com.ollo.api.model.LimitType;
import java.math.BigDecimal;
import java.time.Instant;

/** DTO de salida de una alarma de proceso completa (incluye su ciclo de vida). */
public class AlarmResponseDto {

    private Long id;
    private String sensorCode;
    private String sensorName;
    private LimitType limitType;
    private AlarmPriority priority;
    private String message;
    private BigDecimal triggerValue;
    private BigDecimal limitValue;


    private Instant raisedAt;
    private Instant clearedAt;
    private Instant acknowledgedAt;
    private String acknowledgedByUsername;
    private String ackComment;

    // Estado calculado útil para el fronten
    private boolean acknowledged;

    public AlarmResponseDto(Long id, String sensorCode, String sensorName, LimitType limitType,
                            AlarmPriority priority, String message, BigDecimal triggerValue,
                            BigDecimal limitValue, Instant raisedAt, Instant clearedAt,
                            Instant acknowledgedAt, String acknowledgedByUsername, String ackComment) {
        this.id = id;
        this.sensorCode = sensorCode;
        this.sensorName = sensorName;
        this.limitType = limitType;
        this.priority = priority;
        this.message = message;
        this.triggerValue = triggerValue;
        this.limitValue = limitValue;
        this.raisedAt = raisedAt;
        this.clearedAt = clearedAt;
        this.acknowledgedAt = acknowledgedAt;
        this.acknowledgedByUsername = acknowledgedByUsername;
        this.ackComment = ackComment;
        this.acknowledged = (acknowledgedAt != null);
    }

     public Long getId() {
        return id;
    }

    public String getSensorCode() {
        return sensorCode;
    }

    public String getSensorName() {
        return sensorName;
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

    public String getAcknowledgedByUsername() {
        return acknowledgedByUsername;
    }

    public String getAckComment() {
        return ackComment;
    }

    public boolean isAcknowledged() {
        return acknowledged;
    }
}