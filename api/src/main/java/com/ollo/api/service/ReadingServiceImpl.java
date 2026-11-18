package com.ollo.api.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.ollo.api.dto.ReadingPointResponseDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.model.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.ollo.api.dto.ReadingItemDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.ReadingMapper;
import com.ollo.api.repository.AlarmRepository;
import com.ollo.api.repository.DeviceRepository;
import com.ollo.api.repository.ProcessParameterRepository;
import com.ollo.api.repository.ReadingRepository;
import com.ollo.api.repository.SensorRepository;



/**
 * Implementación por defecto de {@link ReadingService}.
 *
 * Gestiona la ingesta de lecturas desde los dispositivos: valida la
 * calidad de cada medida contra el rango del instrumento, mantiene al
 * día el estado de conexión del dispositivo, calcula las variables
 * derivadas (RT-101) y evalúa las alarmas tras cada lectura.
 */
@Service
@Validated
public class ReadingServiceImpl implements ReadingService {


    private static final Duration MAX_HISTORY_RANGE = Duration.ofHours(8);
    private final DeviceRepository deviceRepository;
    private final SensorRepository sensorRepository;
    private final ReadingRepository readingRepository;
    private final ReadingMapper readingMapper;
    private final ProcessParameterRepository parameterRepository;
    private final AlarmRepository alarmRepository;
    private final EventLogService eventLogService;

    public ReadingServiceImpl(DeviceRepository deviceRepository, SensorRepository sensorRepository, ReadingRepository readingRepository, ReadingMapper readingMapper, ProcessParameterRepository parameterRepository, AlarmRepository alarmRepository, EventLogService eventLogService) {
        this.deviceRepository = deviceRepository;
        this.sensorRepository = sensorRepository;
        this.readingRepository = readingRepository;
        this.readingMapper = readingMapper;
        this.parameterRepository = parameterRepository;
        this.alarmRepository = alarmRepository;
        this.eventLogService = eventLogService;
    }

    /**
     * {@inheritDoc}
     *
     * <p>Esta implementación procesa cada lectura del mensaje en el orden
     * en que llega:
     * <ol>
     *   <li>Busca el dispositivo por su código.</li>
     *   <li>Para cada lectura, busca el sensor correspondiente, determina
     *       la calidad comparando con el rango del instrumento, guarda la
     *       lectura y evalúa si genera o cierra una alarma.</li>
     *   <li>Si entre las lecturas hay un FT-101 con calidad GOOD y caudal
     *       superior a 0,1 L/min, calcula y guarda RT-101 con la misma
     *       fecha que el FT-101 de origen.</li>
     *   <li>Marca el dispositivo como visto con el momento de las medidas.</li>
     * </ol>
     *
     * <p>Toda la operación corre dentro de una única transacción: si falla
     * cualquier paso, nada se persiste.
     */
    @Transactional()
    @Override
    public void ingest(ReadingRequestDto dto) {
        Device device = deviceRepository.findByCode(dto.getDevice())
                .orElse(null);
        if (device == null) {
            throw new ResourceNotFoundException("Unknown device: " + dto.getDevice());
        }

        Reading ftReading = null;
        for (ReadingItemDto item : dto.getReadings()) {
            Sensor sensor = sensorRepository.findByDeviceAndTag(device, item.getTag())
                    .orElseThrow(() -> new ResourceNotFoundException(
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


    /** Decide si una lectura está dentro del rango del instrumento. */
    private ReadingQuality qualityOf(Sensor sensor, BigDecimal value) {
        boolean inRange = value.compareTo(sensor.getRangeMin()) >= 0
                && value.compareTo(sensor.getRangeMax()) <= 0;
        if (inRange) {
            return ReadingQuality.GOOD;
        } else {
            return ReadingQuality.BAD;
        }
    }


        /**
     * Calcula el tiempo de retención RT-101 a partir de una lectura de
     * FT-101 y del volumen configurado del tubo de mantenimiento, con la
     * fórmula {@code RT = volumen / caudal × 60} (segundos). La lectura
     * resultante hereda la calidad y el momento de FT-101.
     *
     * @param device    dispositivo al que pertenece la lectura.
     * @param ftReading lectura de FT-101 (caudal) a partir de la cual
     *                  calcular RT-101.
     * @throws ResourceNotFoundException si no está configurado el
     *         parámetro {@code holding_tube_volume} del dispositivo o si
     *         no existe el sensor RT-101.
     */
    private void calculateHoldingTime(Device device, Reading ftReading) {
        ProcessParameter param = parameterRepository.findByDeviceAndParamKey(device, "holding_tube_volume").orElse(null);
        BigDecimal holdingTime;
        if (param == null) {
            throw new ResourceNotFoundException("Maintenance tube volume parameter not found for device");

        }

        holdingTime = param.getParamValue().divide(ftReading.getMeasuredValue(), 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(60));

        Sensor rtSensor = sensorRepository.findByDeviceAndTag(device, "RT-101").orElse(null);

        if (rtSensor == null) {
            throw new ResourceNotFoundException("Sensor RT-101 not found for device");
        }

        Reading rtReading = new Reading(rtSensor, holdingTime, ftReading.getQuality(), ftReading.getMeasuredAt());
        readingRepository.save(rtReading);
        evaluateAlarm(rtReading);

    }


        /**
     * Evalúa la alarma asociada a una lectura y actúa en consecuencia:
     * crea una nueva alarma si la lectura cruzó un límite y no había
     * una abierta; cierra la alarma abierta si la lectura ha vuelto a
     * la normalidad; no hace nada si la condición no ha cambiado.
     *
     * Las lecturas con calidad UNCERTAIN o BAD no disparan ni cierran
     * alarmas.
     *
     * @param reading lectura recién guardada sobre la que evaluar.
     */
    private void evaluateAlarm(Reading reading) {
        if (reading.getQuality().equals(ReadingQuality.UNCERTAIN) || reading.getQuality().equals(ReadingQuality.BAD)) {
            return;
        }
        Sensor sensor = reading.getSensor();
        AlarmState alarmState = AlarmState.evaluate(reading.getMeasuredValue(), sensor.getLimitLl(), sensor.getLimitL(), sensor.getLimitH(), sensor.getLimitHh());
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
                eventLogService.log(EventType.ALARM_CLEARED, "Se despejó la alarma de " + alarm.getSensor().getTag() + " (" + alarm.getLimitType() + ")", null,alarm.getSensor().getDevice());

            }
        } else {
            if (alarm == null) {
                String message = buildMessage(sensor, toLimitType(alarmState),limit);
                Alarm newAlarm = new Alarm(sensor, toLimitType(alarmState), alarmPriority, message, reading.getMeasuredValue(), limit, reading.getMeasuredAt());
                alarmRepository.save(newAlarm);
                eventLogService.log(EventType.ALARM_RAISED, "Se disparó la alarma de " + sensor.getTag() + " (" + toLimitType(alarmState) + ")", null,newAlarm.getSensor().getDevice());


            }else{
                if (alarm.getLimitType() != toLimitType(alarmState)) {
                    alarm.clear(reading.getMeasuredAt());
                    alarmRepository.save(alarm);

                    eventLogService.log(EventType.ALARM_CLEARED, "Se despejó la alarma de " + alarm.getSensor().getTag() + " (" + alarm.getLimitType() + ")", null,alarm.getSensor().getDevice());


                    String message = buildMessage(sensor, toLimitType(alarmState),limit);
                    Alarm newAlarm = new Alarm(sensor, toLimitType(alarmState), alarmPriority, message, reading.getMeasuredValue(), limit, reading.getMeasuredAt());
                    alarmRepository.save(newAlarm);



                    eventLogService.log(EventType.ALARM_RAISED, "Se disparó la alarma de " + sensor.getTag() + " (" + toLimitType(alarmState) + ")", null,newAlarm.getSensor().getDevice());


                }
            }
        }
    }


    /** Traduce el estado de alarma al tipo de límite que se cruzó. */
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


        /**
     * Construye el texto humano que se guarda en la alarma. Formato:
     * {@code TAG - Alarma TIPO (valor unidad)}, con el número formateado
     * con una cifra decimal y la coma como separador decimal.
     *
     * @param sensor     sensor que disparó la alarma.
     * @param limitType  tipo de límite cruzado (LL, L, H o HH).
     * @param limitValue valor del límite que se cruzó.
     * @return texto listo para mostrar al operador.
     */
    private String buildMessage(Sensor sensor, LimitType limitType, BigDecimal limitValue) {

        return String.format(Locale.of("es", "ES"), "%s - Alarma %s (%.1f %s)", sensor.getTag(), limitType.name(), limitValue.doubleValue(),sensor.getUnit());
    }


    @Override
    @Transactional(readOnly = true)
    public List<ReadingPointResponseDto> findHistory(String tag, Instant from, Instant to){
        if(from.isAfter(to)){
            throw  new InvalidRequestException(
                    "From must be before to");
        }

        Duration requestRange=Duration.between(from,to);
        if(requestRange.compareTo(MAX_HISTORY_RANGE) > 0){
            throw  new InvalidRequestException(
                    "Requested range exceeds the maximum of " + MAX_HISTORY_RANGE.toHours() + " hours");
        }

        Sensor sensor = sensorRepository.findByTag(tag).orElse(null);

        if(sensor == null){
           throw  new ResourceNotFoundException(
                    "Unknown sensor " + tag);

        }

        List<Reading> readings = readingRepository.findBySensorAndMeasuredAtBetweenOrderByMeasuredAtAsc(sensor,from,to);
        List<ReadingPointResponseDto> readingPointResponseDtoList= new ArrayList<>();
       for(Reading reading:readings){
           readingPointResponseDtoList.add(readingMapper.toReadingPoint(reading));
       }
       return readingPointResponseDtoList;
    }
}
