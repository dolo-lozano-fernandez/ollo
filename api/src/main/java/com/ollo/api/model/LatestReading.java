package com.ollo.api.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;
import java.math.BigDecimal;
import java.time.Instant;


/** Vista {@code v_latest_reading}: último valor registrado de cada sensor activo. */
@Entity
@Immutable
@Table(name = "v_latest_reading")
public class LatestReading {

    @Id
    @Column(name = "sensor_id")
    private Long sensorId;

    @Column(name = "tag")
    private String tag;

    @Column(name = "name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private SensorType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "source")
    private SensorSource source;

    @Column(name = "unit")
    private String unit;

    @Column(name = "device_code")
    private String deviceCode;

    @Column(name = "online")
    private Boolean online;

    @Column(name = "measured_value")
    private BigDecimal measuredValue;

@Enumerated(EnumType.STRING)
    @Column(name = "quality")
    private ReadingQuality quality;

    @Column(name = "measured_at")
    private Instant measuredAt;

    @Column(name = "limit_ll")
    private BigDecimal limitLl;

    @Column(name = "limit_l")
    private BigDecimal limitL;

    @Column(name = "limit_h")
    private BigDecimal limitH;

    @Column(name = "limit_hh")
    private BigDecimal limitHh;


    public LatestReading() {
    }

    public BigDecimal getLimitLl() {
        return limitLl;
    }

    public BigDecimal getLimitL() {
        return limitL;
    }

    public BigDecimal getLimitH() {
        return limitH;
    }

    public BigDecimal getLimitHh() {
        return limitHh;
    }

    public Long getSensorId() {
        return sensorId;
    }

    public String getTag() {
        return tag;
    }

    public String getName() {
        return name;
    }

    public SensorType getType() {
        return type;
    }

    public SensorSource getSource() {
        return source;
    }

    public String getUnit() {
        return unit;
    }

    public String getDeviceCode() {
        return deviceCode;
    }

    public Boolean getOnline() {
        return online;
    }

    public BigDecimal getMeasuredValue() {
        return measuredValue;
    }

    public ReadingQuality getQuality() {
        return quality;
    }

    public Instant getMeasuredAt() {
        return measuredAt;
    }
}