package com.ollo.api.service;

import com.ollo.api.repository.DeviceRepository;
import com.ollo.api.repository.ReadingRepository;
import com.ollo.api.repository.SensorRepository;
import org.springframework.stereotype.Service;

@Service
public class ReadingService {
    private final DeviceRepository deviceRepository;
    private final SensorRepository sensorRepository;
    private  final ReadingRepository readingRepository;

    public ReadingService(DeviceRepository deviceRepository, SensorRepository sensorRepository, ReadingRepository readingRepository) {
        this.deviceRepository = deviceRepository;
        this.sensorRepository = sensorRepository;
        this.readingRepository = readingRepository;
    }



}
