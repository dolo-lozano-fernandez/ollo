package com.ollo.api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;


/** Medida individual de un sensor en un instante dado; forma el histórico. */
@Entity
@Table(name = "reading")
public class Reading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;
    @Column(name = "measured_value", nullable = false, precision = 10, scale = 3)
    private BigDecimal measuredValue;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReadingQuality quality;
    @Column(name = "measured_at", nullable = false)
    private Instant measuredAt;
    @Column(name = "received_at", nullable = false, insertable = false, updatable = false)
    private Instant receivedAt;

    public Reading() {
    }

    public Reading(Sensor sensor, BigDecimal measuredValue, ReadingQuality quality, Instant measuredAt) {
        this.sensor = sensor;
        this.measuredValue = measuredValue;
        this.quality = quality;
        this.measuredAt = measuredAt;
    }

    public Long getId() {
        return id;
    }

    public Sensor getSensor() {
        return sensor;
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

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSensor(Sensor sensor) {
        this.sensor = sensor;
    }

    public void setMeasuredValue(BigDecimal measuredValue) {
        this.measuredValue = measuredValue;
    }

    public void setQuality(ReadingQuality quality) {
        this.quality = quality;
    }

    public void setMeasuredAt(Instant measuredAt) {
        this.measuredAt = measuredAt;
    }

    public void setReceivedAt(Instant receivedAt) {
        this.receivedAt = receivedAt;
    }
}