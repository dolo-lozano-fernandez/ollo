package com.ollo.api.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import com.ollo.api.dto.ReadingItemDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.mapper.ReadingMapper;
import com.ollo.api.model.AlarmState;
import com.ollo.api.model.Device;
import com.ollo.api.model.LimitType;
import com.ollo.api.model.ProcessParameter;
import com.ollo.api.model.Reading;
import com.ollo.api.model.ReadingQuality;
import com.ollo.api.model.Sensor;
import com.ollo.api.model.Alarm;
import com.ollo.api.model.AlarmPriority;
import com.ollo.api.repository.DeviceRepository;
import com.ollo.api.repository.ProcessParameterRepository;
import com.ollo.api.repository.ReadingRepository;
import com.ollo.api.repository.SensorRepository;
import com.ollo.api.repository.AlarmRepository;

@Service
@Validated
public class ReadingServiceImpl implements ReadingService {

    private final DeviceRepository deviceRepository;
    private final SensorRepository sensorRepository;
    private final ReadingRepository readingRepository;
    private final ReadingMapper readingMapper;
    private final ProcessParameterRepository parameterRepository;
    private final AlarmRepository alarmRepository;

    public ReadingServiceImpl(DeviceRepository deviceRepository,
            SensorRepository sensorRepository,
            ReadingRepository readingRepository,
            ReadingMapper readingMapper, ProcessParameterRepository parameterRepository, AlarmRepository alarmRepository) {
        this.deviceRepository = deviceRepository;
        this.sensorRepository = sensorRepository;
        this.readingRepository = readingRepository;
        this.readingMapper = readingMapper;
        this.parameterRepository = parameterRepository;
        this.alarmRepository = alarmRepository;
    }

    @Transactional(readOnly=true)
    @Override
    public void ingest(ReadingRequestDto dto) {
        Device device = deviceRepository.findByCode(dto.getDevice())
                .orElse(null);
        if (device == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Unknown device: " + dto.getDevice());
        }

        Reading ftReading = null;
        for (ReadingItemDto item : dto.getReadings()) {
            Sensor sensor = sensorRepository.findByDeviceAndTag(device, item.getTag())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Unknown sensor " + item.getTag() + " for device " + dto.getDevice()));

            ReadingQuality quality = qualityOf(sensor, BigDecimal.valueOf(item.getValue()));
            Reading reading = readingMapper.toEntity(item, sensor, dto.getTimestamp(), quality);

            readingRepository.save(reading);
            evaluateAlarm(reading);

            if (sensor.getTag().equals("FT-101")) {
                ftReading = reading;
            }

        }

        if (ftReading != null && ftReading.getQuality().equals(ReadingQuality.GOOD) && ftReading.getMeasuredValue().compareTo(BigDecimal.valueOf(0.1)) > 0) {
            calculateHoldingTime(device, ftReading);
        }

        device.markSeen(dto.getTimestamp());
    }

    private ReadingQuality qualityOf(Sensor sensor, BigDecimal value) {
        boolean inRange = value.compareTo(sensor.getRangeMin()) >= 0
                && value.compareTo(sensor.getRangeMax()) <= 0;
        if (inRange) {
            return ReadingQuality.GOOD;
        } else {
            return ReadingQuality.BAD;
        }
    }

    private void calculateHoldingTime(Device device, Reading ftReading) {
        ProcessParameter param = parameterRepository.findByDeviceAndParamKey(device, "holding_tube_volume").orElse(null);
        BigDecimal holdingTime = null;
        if (param == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Maintenance tube volume parameter not found for device");

        }

        holdingTime = param.getParamValue().divide(ftReading.getMeasuredValue(), 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(60));

        Sensor rtSensor = sensorRepository.findByDeviceAndTag(device, "RT-101").orElse(null);

        if (rtSensor == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sensor RT-101 not found for device");

        }

        Reading rtReading = new Reading(rtSensor, holdingTime, ftReading.getQuality(), ftReading.getMeasuredAt());
        readingRepository.save(rtReading);
        evaluateAlarm(rtReading);

    }

    private void evaluateAlarm(Reading reading) {
        if (reading.getQuality().equals(ReadingQuality.UNCERTAIN) || reading.getQuality().equals(ReadingQuality.BAD)) {
            return;
        }
        Sensor sensor = reading.getSensor();
        AlarmState alarmState = AlarmState.evaluate(reading.getMeasuredValue(), reading.getSensor());
        AlarmPriority alarmPriority = null;
        BigDecimal limit = null;

        if (alarmState.equals(AlarmState.HIGH) || alarmState.equals(AlarmState.LOW)) {
            alarmPriority = AlarmPriority.MEDIUM;
            if (alarmState.equals(AlarmState.HIGH)) {
                limit = sensor.getLimitH();
            } else if (alarmState.equals(AlarmState.LOW)) {
                limit = sensor.getLimitL();
            }
        }
        if (alarmState.equals(AlarmState.HIGH_HIGH) || alarmState.equals(AlarmState.LOW_LOW)) {
            alarmPriority = AlarmPriority.CRITICAL;

            if (alarmState.equals(AlarmState.HIGH_HIGH)) {
                limit = sensor.getLimitHh();
            } else if (alarmState.equals(AlarmState.LOW_LOW)) {
                limit = sensor.getLimitLl();
            }

        }

        Alarm alarm = alarmRepository.findBySensorAndClearedAtIsNull(reading.getSensor()).orElse(null);

        if (alarmState == AlarmState.NORMAL) {
            if (alarm != null) {
                alarm.clear(reading.getMeasuredAt());
                alarmRepository.save(alarm);
            } else {
                return;
            }
        } else {
            if (alarm != null) {
                return;
            } else {
                String message = buildMessage(sensor, toLimitType(alarmState),limit);
                Alarm newAlarm = new Alarm(sensor, toLimitType(alarmState), alarmPriority, message, reading.getMeasuredValue(), limit, reading.getMeasuredAt());
                alarmRepository.save(newAlarm);

            }
        }
    }

    private LimitType toLimitType(AlarmState state) {
        return switch (state) {
            case LOW ->
                LimitType.L;
            case LOW_LOW ->
                LimitType.LL;
            case HIGH ->
                LimitType.H;
            case HIGH_HIGH ->
                LimitType.HH;
            default ->
                throw new IllegalArgumentException("No LimitType for " + state);
        };

    }

    private String buildMessage(Sensor sensor, LimitType limitType, BigDecimal limitValue) {

        return String.format(Locale.of("es", "ES"), "%s - Alarma %s (%.1f %s)", sensor.getTag(), limitType.name(), limitValue.doubleValue(),sensor.getUnit());
    }

}
