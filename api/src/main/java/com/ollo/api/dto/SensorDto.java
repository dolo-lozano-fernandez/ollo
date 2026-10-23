package com.ollo.api.dto;

import com.ollo.api.model.Sensor;
import com.ollo.api.model.SensorSource;
import com.ollo.api.model.SensorType;

import java.math.BigDecimal;

public record SensorDto(
        Integer id,
        String tag,
        String name,
        SensorType type,
        SensorSource source,
        String unit,
        BigDecimal rangeMin,
        BigDecimal rangeMax,
        BigDecimal limitLl,
        BigDecimal limitL,
        BigDecimal limitH,
        BigDecimal limitHh
) {

    public static SensorDto from(Sensor sensor) {
        return new SensorDto(
                sensor.getId(),
                sensor.getTag(),
                sensor.getName(),
                sensor.getType(),
                sensor.getSource(),
                sensor.getUnit(),
                sensor.getRangeMin(),
                sensor.getRangeMax(),
                sensor.getLimitLl(),
                sensor.getLimitL(),
                sensor.getLimitH(),
                sensor.getLimitHh()
        );
    }
}