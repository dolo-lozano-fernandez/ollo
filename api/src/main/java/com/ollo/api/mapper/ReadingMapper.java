package com.ollo.api.mapper;

import com.ollo.api.dto.ReadingItemDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.model.Reading;
import com.ollo.api.model.ReadingQuality;
import com.ollo.api.model.Sensor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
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
