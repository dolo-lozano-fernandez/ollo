package com.ollo.api.dto;

import com.ollo.api.model.ReadingQuality;

import java.math.BigDecimal;
import java.time.Instant;

public class ReadingPointResponseDto {
    private final Instant measuredAt;
    private final BigDecimal measuredValue;
    private final ReadingQuality quality;


    public ReadingPointResponseDto(Instant measuredAt, BigDecimal measuredValue, ReadingQuality quality) {
        this.measuredAt = measuredAt;
        this.measuredValue = measuredValue;
        this.quality = quality;
    }

    public Instant getMeasuredAt() {
        return measuredAt;
    }

    public BigDecimal getMeasuredValue() {
        return measuredValue;
    }

    public ReadingQuality getQuality() {
        return quality;
    }
}
