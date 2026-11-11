package com.ollo.api.model;

import java.math.BigDecimal;


/** Zona de alarma en la que cae una lectura (NORMAL, LOW, LOW_LOW, HIGH, HIGH_HIGH). */
public enum AlarmState {
    NORMAL, LOW, LOW_LOW, HIGH, HIGH_HIGH;

    public static AlarmState evaluate(BigDecimal value, BigDecimal limitLl, BigDecimal limitL,
                                      BigDecimal limitH, BigDecimal limitHh){
        if (limitLl != null && value.compareTo(limitLl) < 0) {
            return LOW_LOW;
        }

        if (limitL != null && value.compareTo(limitL) < 0) {
            return LOW;
        }

        if (limitHh != null && value.compareTo(limitHh) > 0) {
            return HIGH_HIGH;
        }

        if (limitH != null && value.compareTo(limitH) > 0) {
            return HIGH;
        }
        return NORMAL;
    }
}
