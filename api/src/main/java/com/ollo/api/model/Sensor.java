package com.ollo.api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;


/** Instrumento de medida o variable calculada de un dispositivo, con su rango y límites LL/L/H/HH. */
@Entity
@Table(name="sensor")
public class Sensor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "device_id",nullable = false)
    private Device device;
    @Column(nullable = false, length = 20)
    private String tag;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SensorType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SensorSource source;

    @Column(nullable = false, length = 10)
    private String unit;

    @Column(name = "range_min", nullable = false, precision = 10, scale = 3)
    private BigDecimal rangeMin;

    @Column(name = "range_max", nullable = false, precision = 10, scale = 3)
    private BigDecimal rangeMax;

    @Column(name = "limit_ll", precision = 10, scale = 3)
    private BigDecimal limitLl;

    @Column(name = "limit_l", precision = 10, scale = 3)
    private BigDecimal limitL;

    @Column(name = "limit_h", precision = 10, scale = 3)
    private BigDecimal limitH;

    @Column(name = "limit_hh", precision = 10, scale = 3)
    private BigDecimal limitHh;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private Instant createdAt;


    protected Sensor() {
        // Required by JPA
    }

    public Integer getId() {
        return id;
    }

    public Device getDevice() {
        return device;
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

    public BigDecimal getRangeMin() {
        return rangeMin;
    }

    public BigDecimal getRangeMax() {
        return rangeMax;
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

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setLimitLl(BigDecimal limitLl) {
        this.limitLl = limitLl;
    }

    public void setLimitL(BigDecimal limitL) {
        this.limitL = limitL;
    }

    public void setLimitH(BigDecimal limitH) {
        this.limitH = limitH;
    }

    public void setLimitHh(BigDecimal limitHh) {
        this.limitHh = limitHh;
    }
}
