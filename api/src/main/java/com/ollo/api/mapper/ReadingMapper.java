package com.ollo.api.mapper;

import java.math.BigDecimal;
import java.time.Instant;

import org.springframework.stereotype.Component;

import com.ollo.api.dto.ReadingItemDto;
import com.ollo.api.model.Reading;
import com.ollo.api.model.ReadingQuality;
import com.ollo.api.model.Sensor;

/**
 * Convierte entre el DTO de entrada {@link ReadingItemDto} y la
 * entidad {@link Reading}, añadiendo el sensor, el momento de la
 * medida y la calidad decidida por el servicio.
 */
@Component
public class ReadingMapper {

    public Reading toEntity(ReadingItemDto item, Sensor sensor, Instant measuredAt, ReadingQuality quality) {
        Reading entity = new Reading();
        entity.setSensor(sensor);                 // el objeto Sensor, no el texto del device
        entity.setMeasuredAt(measuredAt);
        entity.setMeasuredValue(BigDecimal.valueOf(item.getValue()));
        entity.setQuality(quality);
        return entity;
    }
}
