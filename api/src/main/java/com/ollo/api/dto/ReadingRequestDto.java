package com.ollo.api.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;


/** Cuerpo de la petición de 
 * {@code POST /api/readings}: código del dispositivo, momento y lista de lecturas. */
public class ReadingRequestDto {
    private String device;
    private Instant timestamp;
    private List<ReadingItemDto> readings = new ArrayList<>();

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public List<ReadingItemDto> getReadings() {
        return readings;
    }

    public void setReadings(List<ReadingItemDto> readings) {
        this.readings = readings;
    }
}
