package com.ollo.api.service;

import com.ollo.api.dto.ReadingItemDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.mapper.ReadingMapper;
import com.ollo.api.model.*;
import com.ollo.api.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReadingServiceImplTest {

    @Mock private DeviceRepository deviceRepository;
    @Mock private SensorRepository sensorRepository;
    @Mock private ReadingRepository readingRepository;
    @Mock private ReadingMapper readingMapper;
    @Mock private ProcessParameterRepository parameterRepository;
    @Mock private AlarmRepository alarmRepository;
    @Mock private EventLogService eventLogService;

    @InjectMocks
    private ReadingServiceImpl readingService;

    @Test
    void caudal_good_calculaYGuardaTiempoRetencion() {
        Device device = mock(Device.class);
        when(deviceRepository.findByCode("ESP32-01")).thenReturn(Optional.of(device));

        // FT-101 (caudal) con calidad GOOD, en zona NORMAL
        Sensor ftSensor = mock(Sensor.class);
        when(ftSensor.getTag()).thenReturn("FT-101");
        when(ftSensor.getRangeMin()).thenReturn(new BigDecimal("0"));
        when(ftSensor.getRangeMax()).thenReturn(new BigDecimal("30"));
        when(ftSensor.getLimitLl()).thenReturn(new BigDecimal("2"));
        when(ftSensor.getLimitL()).thenReturn(new BigDecimal("5"));
        when(ftSensor.getLimitH()).thenReturn(new BigDecimal("25"));
        when(ftSensor.getLimitHh()).thenReturn(new BigDecimal("28"));
        when(sensorRepository.findByDeviceAndTag(device, "FT-101"))
                .thenReturn(Optional.of(ftSensor));

        Instant ts = Instant.now();

        ReadingItemDto item = new ReadingItemDto();
        item.setTag("FT-101");
        item.setValue(12.0);

        Reading ftReading = mock(Reading.class);
        when(ftReading.getQuality()).thenReturn(ReadingQuality.GOOD);
        when(ftReading.getMeasuredValue()).thenReturn(new BigDecimal("12.0"));
        when(ftReading.getSensor()).thenReturn(ftSensor);
        when(ftReading.getMeasuredAt()).thenReturn(ts);
        when(readingMapper.toEntity(eq(item), eq(ftSensor), eq(ts), eq(ReadingQuality.GOOD)))
                .thenReturn(ftReading);

        when(alarmRepository.findBySensorAndClearedAtIsNull(ftSensor))
                .thenReturn(Optional.empty());

        // Parámetro del tubo de mantenimiento: 6,28 L
        ProcessParameter param = mock(ProcessParameter.class);
        when(param.getParamValue()).thenReturn(new BigDecimal("6.28"));
        when(parameterRepository.findByDeviceAndParamKey(device, "holding_tube_volume"))
                .thenReturn(Optional.of(param));

        // RT-101 (tiempo de retención): 6,28 / 12 × 60 = 31,4 s → NORMAL (h/hh nulos)
        Sensor rtSensor = mock(Sensor.class);
        when(rtSensor.getLimitLl()).thenReturn(new BigDecimal("10"));
        when(rtSensor.getLimitL()).thenReturn(new BigDecimal("15"));
        when(rtSensor.getLimitH()).thenReturn(null);
        when(rtSensor.getLimitHh()).thenReturn(null);
        when(sensorRepository.findByDeviceAndTag(device, "RT-101"))
                .thenReturn(Optional.of(rtSensor));

        when(alarmRepository.findBySensorAndClearedAtIsNull(rtSensor))
                .thenReturn(Optional.empty());

        readingService.ingest(buildDto("ESP32-01", ts, item));

        // Se guardan DOS lecturas: la de FT-101 y la derivada de RT-101
        verify(readingRepository, times(2)).save(any(Reading.class));
    }

    @Test
    void caudal_bad_noCalculaTiempoRetencion() {
        Device device = mock(Device.class);
        when(deviceRepository.findByCode("ESP32-01")).thenReturn(Optional.of(device));

        Sensor ftSensor = mock(Sensor.class);
        when(ftSensor.getTag()).thenReturn("FT-101");
        when(ftSensor.getRangeMin()).thenReturn(new BigDecimal("0"));
        when(sensorRepository.findByDeviceAndTag(device, "FT-101"))
                .thenReturn(Optional.of(ftSensor));

        Instant ts = Instant.now();

        ReadingItemDto item = new ReadingItemDto();
        item.setTag("FT-101");
        item.setValue(-127.0);

        // Calidad BAD: evaluateAlarm sale sin tocar alarmas, y no se calcula RT-101
        Reading ftReading = mock(Reading.class);
        when(ftReading.getQuality()).thenReturn(ReadingQuality.BAD);
        when(readingMapper.toEntity(eq(item), eq(ftSensor), eq(ts), eq(ReadingQuality.BAD)))
                .thenReturn(ftReading);

        readingService.ingest(buildDto("ESP32-01", ts, item));

        // Solo un save: el de FT-101; RT-101 nunca se calcula
        verify(readingRepository, times(1)).save(any(Reading.class));
        verify(parameterRepository, never()).findByDeviceAndParamKey(any(), any());
    }

    private ReadingRequestDto buildDto(String device, Instant ts, ReadingItemDto item) {
        ReadingRequestDto dto = new ReadingRequestDto();
        dto.setDevice(device);
        dto.setTimestamp(ts);
        dto.setReadings(List.of(item));
        return dto;
    }
}