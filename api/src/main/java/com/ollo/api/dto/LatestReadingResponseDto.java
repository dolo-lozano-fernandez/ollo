package com.ollo.api.dto;

import com.ollo.api.model.AlarmState;
import com.ollo.api.model.ReadingQuality;
import com.ollo.api.model.SensorSource;
import com.ollo.api.model.SensorType;

import java.math.BigDecimal;
import java.time.Instant;

/** DTO de salida del último valor de un sensor; cuerpo de {@code GET /api/readings/latest}. */
public class LatestReadingResponseDto {

    private Long sensorId;
    private String tag;
    private String name;
    private SensorType type;
    private SensorSource source;
    private String unit;
    private String deviceCode;
    private Boolean online;
     private BigDecimal measuredValue;
    private ReadingQuality quality;
    private Instant measuredAt;
    private AlarmState alarmState;


    public Long getSensorId() { return sensorId; }
    public void setSensorId(Long sensorId) { this.sensorId = sensorId; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public SensorType getType() { return type; }
    public void setType(SensorType type) { this.type = type; }

    public SensorSource getSource() { return source; }
    public void setSource(SensorSource source) { this.source = source; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getDeviceCode() { return deviceCode; }
    public void setDeviceCode(String deviceCode) { this.deviceCode = deviceCode; }

    public Boolean getOnline() { return online; }
    public void setOnline(Boolean online) { this.online = online; }

    public BigDecimal getMeasuredValue() { return measuredValue; }
    public void setMeasuredValue(BigDecimal measuredValue) { this.measuredValue = measuredValue; }

    public ReadingQuality getQuality() { return quality; }
    public void setQuality(ReadingQuality quality) { this.quality = quality; }

    public Instant getMeasuredAt() { return measuredAt; }
    public void setMeasuredAt(Instant measuredAt) { this.measuredAt = measuredAt; }

    public AlarmState getAlarmState() {
        return alarmState;
    }

    public void setAlarmState(AlarmState alarmState) {
        this.alarmState = alarmState;
    }
}