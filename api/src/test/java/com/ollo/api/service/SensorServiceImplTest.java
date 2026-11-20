package com.ollo.api.service;

import com.ollo.api.dto.SensorResponseDto;
import com.ollo.api.dto.UpdateSensorLimitsRequestDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.SensorMapper;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.EventType;
import com.ollo.api.model.Sensor;
import com.ollo.api.repository.AppUserRepository;
import com.ollo.api.repository.SensorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.notNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SensorServiceImplTest {

    @Mock
    private SensorRepository sensorRepository;
    @Mock
    private SensorMapper sensorMapper;
    @Mock
    private AppUserRepository appUserRepository;
    @Mock
    private EventLogService eventLogService;

    @InjectMocks
    private SensorServiceImpl sensorService;

    @Test
    void sensorQueNoExisteLanzaExcepcion(){
        when(sensorRepository.findById(1)).thenReturn(Optional.empty());

        UpdateSensorLimitsRequestDto dto = new UpdateSensorLimitsRequestDto(
                new BigDecimal("1"), new BigDecimal("2"), new BigDecimal("3"), new BigDecimal("4"));

        assertThrows(ResourceNotFoundException.class,()->sensorService.updateSensorLimits(1,dto,"admin"));

    }

    @Test
    void todosLosLimitesNulosLanzaException(){
        Sensor sensor = mock(Sensor.class);
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));

        UpdateSensorLimitsRequestDto dto = new UpdateSensorLimitsRequestDto(
               null,null,null,null);

        assertThrows(InvalidRequestException.class,()->sensorService.updateSensorLimits(1,dto,"admin"));

    }

    @Test
    void limiteFueraDeRangoLanzaExcepcion(){
        Sensor sensor = mock(Sensor.class);
        when(sensor.getRangeMin()).thenReturn(new BigDecimal("0"));
        when(sensor.getRangeMax()).thenReturn(new BigDecimal("30"));
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));

        UpdateSensorLimitsRequestDto dto = new UpdateSensorLimitsRequestDto(
                new BigDecimal("5"), new BigDecimal("8"), new BigDecimal("20"), new BigDecimal("35"));

        assertThrows(InvalidRequestException.class,()->sensorService.updateSensorLimits(1,dto,"admin"));

    }

    @Test
    void limitesDesordenadosLanzaExcepcion(){
        Sensor sensor = mock(Sensor.class);
        when(sensor.getRangeMin()).thenReturn(new BigDecimal("0"));
        when(sensor.getRangeMax()).thenReturn(new BigDecimal("30"));
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));
        UpdateSensorLimitsRequestDto dto =
        new UpdateSensorLimitsRequestDto(
                new BigDecimal("20"), new BigDecimal("8"), new BigDecimal("25"), new BigDecimal("28"));
        assertThrows(InvalidRequestException.class,()->sensorService.updateSensorLimits(1,dto,"admin"));

    }

    @Test
    void limitesValidosGuardaYDevuelve() {
        Sensor sensor = mock(Sensor.class);
        when(sensor.getRangeMin()).thenReturn(new BigDecimal("0"));
        when(sensor.getRangeMax()).thenReturn(new BigDecimal("30"));
        when(sensorRepository.findById(1)).thenReturn(Optional.of(sensor));

        AppUser user = mock(AppUser.class);
        when(appUserRepository.findByUserName("admin")).thenReturn(Optional.of(user));


        SensorResponseDto esperado = mock(SensorResponseDto.class);
        when(sensorMapper.toResponseDto(sensor)).thenReturn(esperado);


        UpdateSensorLimitsRequestDto dto = new UpdateSensorLimitsRequestDto(
                new BigDecimal("5"), new BigDecimal("8"), new BigDecimal("20"), new BigDecimal("25"));

        SensorResponseDto resultado = sensorService.updateSensorLimits(1, dto, "admin");

        assertEquals(esperado, resultado);

        verify(sensorRepository).save(sensor);

        verify(eventLogService).log(
                eq(EventType.SYSTEM_CONFIG_CHANGE),
                anyString(),
                eq(user),
                any()
        );
    }




}