package com.ollo.api.dto;

import com.ollo.api.model.SensorSource;
import com.ollo.api.model.SensorType;
import java.math.BigDecimal;


/** DTO de salida de un sensor del catálogo; cuerpo de 
 * {@code GET /api/sensors} y {@code GET /api/sensors/{id}}. */
public class SensorResponseDto {

    private Integer id;
    private String tag;
    private String name;
    private SensorType type;
    private SensorSource source;
    private String unit;
    private String deviceName;

    private BigDecimal rangeMin;
    private BigDecimal rangeMax;
    private BigDecimal limitLl;
    private BigDecimal limitL;
    private BigDecimal limitH;
    private BigDecimal limitHh;
    private boolean active;

    public SensorResponseDto(Integer id, String tag, String name, SensorType type, SensorSource source,
                             String unit, String deviceName, BigDecimal rangeMin, BigDecimal rangeMax,
                             BigDecimal limitLl, BigDecimal limitL, BigDecimal limitH, BigDecimal limitHh, boolean active) {
        this.id = id;
        this.tag = tag;
        this.name = name;
        this.type = type;
        this.source = source;
        this.unit = unit;
        this.deviceName = deviceName;
        this.rangeMin = rangeMin;
        this.rangeMax = rangeMax;
        this.limitLl = limitLl;
        this.limitL = limitL;
        this.limitH = limitH;
        this.limitHh = limitHh;
        this.active = active;
    }

    // Getters
    public Integer getId() { return id; }
    public String getTag() { return tag; }
    public String getName() { return name; }
    public SensorType getType() { return type; }
    public SensorSource getSource() { return source; }
    public String getUnit() { return unit; }
    public String getDeviceName() { return deviceName; }
    public BigDecimal getRangeMin() { return rangeMin; }
    public BigDecimal getRangeMax() { return rangeMax; }
    public BigDecimal getLimitLl() { return limitLl; }
    public BigDecimal getLimitL() { return limitL; }
    public BigDecimal getLimitH() { return limitH; }
    public BigDecimal getLimitHh() { return limitHh; }
    public boolean isActive() { return active; }
}