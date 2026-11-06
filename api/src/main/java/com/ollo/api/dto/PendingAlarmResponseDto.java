package com.ollo.api.dto;

import java.math.BigDecimal;
import java.time.Instant;

import com.ollo.api.model.AlarmPriority;
import com.ollo.api.model.LimitType;

/** DTO de salida de una alarma pendiente de ver o reconocer; cuerpo de {@code GET /api/alarms/pending}. */
public class PendingAlarmResponseDto {
    
    private Long id;
    private String tag;
    private String sensorName;
    private LimitType limitType;
    private AlarmPriority priority;
    private String message;
    private BigDecimal triggerValue;
    private BigDecimal limitValue;
    private String unit;
    private Instant raisedAt;
    private Instant clearedAt;
    private Instant acknowledgedAt;
    private String state;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTag() {
        return tag;
    }
    public void setTag(String tag) {
        this.tag = tag;
    }
    public String getSensorName() {
        return sensorName;
    }
    public void setSensorName(String sensorName) {
        this.sensorName = sensorName;
    }
    public LimitType getLimitType() {
        return limitType;
    }
    public void setLimitType(LimitType limitType) {
        this.limitType = limitType;
    }
    public AlarmPriority getPriority() {
        return priority;
    }
    public void setPriority(AlarmPriority priority) {
        this.priority = priority;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public BigDecimal getTriggerValue() {
        return triggerValue;
    }
    public void setTriggerValue(BigDecimal triggerValue) {
        this.triggerValue = triggerValue;
    }
    public BigDecimal getLimitValue() {
        return limitValue;
    }
    public void setLimitValue(BigDecimal limitValue) {
        this.limitValue = limitValue;
    }
    public String getUnit() {
        return unit;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }
    public Instant getRaisedAt() {
        return raisedAt;
    }
    public void setRaisedAt(Instant raisedAt) {
        this.raisedAt = raisedAt;
    }
    public Instant getClearedAt() {
        return clearedAt;
    }
    public void setClearedAt(Instant clearedAt) {
        this.clearedAt = clearedAt;
    }
    public Instant getAcknowledgedAt() {
        return acknowledgedAt;
    }
    public void setAcknowledgedAt(Instant acknowledgedAt) {
        this.acknowledgedAt = acknowledgedAt;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }

    
}
