package com.ollo.api.model;

import java.math.BigDecimal;


/** Zona de alarma en la que cae una lectura (NORMAL, LOW, LOW_LOW, HIGH, HIGH_HIGH). */
public enum AlarmState {
    NORMAL, LOW, LOW_LOW, HIGH, HIGH_HIGH;

    public static AlarmState evaluate(BigDecimal value, Sensor sensor) {
        if (sensor.getLimitLl() != null && value.compareTo(sensor.getLimitLl()) < 0) {
            return LOW_LOW;
        }

        if (sensor.getLimitL() != null && value.compareTo(sensor.getLimitL()) < 0) {
            return LOW;
        }

        if (sensor.getLimitHh() != null && value.compareTo(sensor.getLimitHh()) > 0) {
            return HIGH_HIGH;
        }

        if (sensor.getLimitH() != null && value.compareTo(sensor.getLimitH()) > 0) {
            return HIGH;
        }
        return NORMAL;
    }
}
