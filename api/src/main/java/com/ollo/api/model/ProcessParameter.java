package com.ollo.api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;


/** Constante de proceso configurable por dispositivo (p. ej. volumen del tubo). */
@Entity
@Table(name = "process_parameter")
public class ProcessParameter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "device_id", nullable = false)
    private Device device;
    @Column(name = "param_key", nullable = false)
    private String paramKey;
    @Column(name = "param_value", nullable = false)
    private BigDecimal paramValue;
    @Column(name = "unit", nullable = false)
    private String unit;
    @Column(name = "description")
    private String description;
    @Column(name = "updated_at", nullable = false, insertable = false,updatable = false)
    private Instant updatedAt;

    protected ProcessParameter() {
    }

    public ProcessParameter(Device device, String paramKey, BigDecimal paramValue, String unit) {
        this.device = device;
        this.paramKey = paramKey;
        this.paramValue = paramValue;
        this.unit = unit;
    }

    public Integer getId() {
        return id;
    }


    public Device getDevice() {
        return device;
    }


    public String getParamKey() {
        return paramKey;
    }


    public BigDecimal getParamValue() {
        return paramValue;
    }

    public void setParamValue(BigDecimal paramValue) {
        this.paramValue = paramValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

}
