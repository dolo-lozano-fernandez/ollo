package com.ollo.api.dto;

import java.math.BigDecimal;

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
