package com.ollo.api.dto;

import java.math.BigDecimal;
/**
 * Datos de entrada para actualizar los límites de alarma de un sensor.
 *
 * Los cuatro límites (LL, L, H, HH) pueden venir vacíos, pero el servicio
 * valida que al menos uno llegue, que vayan en orden ascendente y que estén
 * dentro del rango del instrumento.
 */
public class UpdateSensorLimitsRequestDto {

    private BigDecimal limitLl;
    private BigDecimal limitL;
    private BigDecimal limitH;
    private BigDecimal limitHh;


    public UpdateSensorLimitsRequestDto(BigDecimal limitLl, BigDecimal limitL, BigDecimal limitH, BigDecimal limitHh) {
        this.limitLl = limitLl;
        this.limitL = limitL;
        this.limitH = limitH;
        this.limitHh = limitHh;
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
}
