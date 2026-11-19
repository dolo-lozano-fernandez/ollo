package com.ollo.api.dto;

import com.ollo.api.model.AlarmPriority;
import com.ollo.api.model.LimitType;

import java.math.BigDecimal;
import java.time.Instant;


/**
 * Datos de una alarma para el histórico.
 *
 * Representa una alarma ya registrada, con el sensor afectado, su gravedad,
 * los instantes de disparo, despeje y reconocimiento, y quién la reconoció.
 */
public class AlarmHistoryResponseDto {
  public final String tag;
    public final String sensorName;
    public final String unit ;
    public final LimitType limitType;
    public final AlarmPriority priority;
    public final String message;
    public final BigDecimal triggerValue;
    public final BigDecimal limitValue;
    public final Instant raisedAt;
    public final Instant clearedAt;
    public final Instant acknowledgedAt;
    public final String acknowledgedBy;
    public final String ackComment;


    public AlarmHistoryResponseDto(String sensorName, String unit, LimitType limitType, AlarmPriority priority, String message, BigDecimal triggerValue, BigDecimal limitValue, Instant raisedAt, Instant clearedAt, Instant acknowledgedAt, String acknowledgedBy, String ackComment, String tag) {
        this.sensorName = sensorName;
        this.unit = unit;
        this.limitType = limitType;
        this.priority = priority;
        this.message = message;
        this.triggerValue = triggerValue;
        this.limitValue = limitValue;
        this.raisedAt = raisedAt;
        this.clearedAt = clearedAt;
        this.acknowledgedAt = acknowledgedAt;
        this.acknowledgedBy = acknowledgedBy;
        this.ackComment = ackComment;
        this.tag = tag;
    }

    public String getTag() {
        return tag;
    }

    public String getSensorName() {
        return sensorName;
    }

    public String getUnit() {
        return unit;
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

    public String getAcknowledgedBy() {
        return acknowledgedBy;
    }

    public String getAckComment() {
        return ackComment;
    }
}
