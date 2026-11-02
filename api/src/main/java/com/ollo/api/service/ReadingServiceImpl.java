package com.ollo.api.service;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import com.ollo.api.dto.ReadingItemDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.mapper.ReadingMapper;
import com.ollo.api.model.Device;
import com.ollo.api.model.Reading;
import com.ollo.api.model.ReadingQuality;
import com.ollo.api.model.Sensor;
import com.ollo.api.repository.DeviceRepository;
import com.ollo.api.repository.ReadingRepository;
import com.ollo.api.repository.SensorRepository;

@Service
@Validated 
public class ReadingServiceImpl implements ReadingService {

    private final DeviceRepository deviceRepository;
    private final SensorRepository sensorRepository;
    private final ReadingRepository readingRepository;
    private final ReadingMapper readingMapper;

    public ReadingServiceImpl(DeviceRepository deviceRepository,
                              SensorRepository sensorRepository,
                              ReadingRepository readingRepository,
                              ReadingMapper readingMapper) {
        this.deviceRepository = deviceRepository;
        this.sensorRepository = sensorRepository;
        this.readingRepository = readingRepository;
        this.readingMapper = readingMapper;
    }

    @Transactional
    public void ingest(ReadingRequestDto dto) {
        Device device = deviceRepository.findByCode(dto.getDevice())
                .orElse(null);
                if(device == null){
                    throw new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Unknown device: " + dto.getDevice());
                }

        for (ReadingItemDto item : dto.getReadings()) {
            Sensor sensor = sensorRepository.findByDeviceAndTag(device, item.getTag())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Unknown sensor " + item.getTag() + " for device " + dto.getDevice()));

            ReadingQuality quality = qualityOf(sensor, BigDecimal.valueOf(item.getValue()));
            Reading reading = readingMapper.toEntity(item, sensor, dto.getTimestamp(), quality);
            readingRepository.save(reading);
        }

        device.markSeen(dto.getTimestamp());
    }

    private ReadingQuality qualityOf(Sensor sensor, BigDecimal value) {
        boolean inRange = value.compareTo(sensor.getRangeMin()) >= 0
                && value.compareTo(sensor.getRangeMax()) <= 0;
        if(inRange){
            return ReadingQuality.GOOD;
        }else {
            return ReadingQuality.BAD;
        }
    }
}