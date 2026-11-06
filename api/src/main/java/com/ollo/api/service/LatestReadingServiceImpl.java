package com.ollo.api.service;

import com.ollo.api.dto.LatestReadingResponseDto;
import com.ollo.api.mapper.LatestReadingMapper;
import com.ollo.api.model.LatestReading;
import com.ollo.api.repository.LatestReadingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación por defecto de {@link LatestReadingService}. Consulta
 * la vista {@code v_latest_reading}, que ya resuelve el último valor
 * por sensor en una sola lectura.
 */
@Service
public class LatestReadingServiceImpl implements LatestReadingService {
    private  final LatestReadingRepository latestReadingRepository;
    private final LatestReadingMapper latestReadingMapper;

    public LatestReadingServiceImpl(LatestReadingRepository latestReadingRepository, LatestReadingMapper latestReadingMapper) {
        this.latestReadingRepository = latestReadingRepository;
        this.latestReadingMapper = latestReadingMapper;
    }

    @Transactional(readOnly = true)
    @Override
    public List<LatestReadingResponseDto> findLatest() {
       List<LatestReading> readings = latestReadingRepository.findAllByOrderByTagAsc();
        List<LatestReadingResponseDto> readingsDto = new ArrayList<>();
       for(LatestReading reading : readings){
            LatestReadingResponseDto dto = latestReadingMapper.toDto(reading);
            readingsDto.add(dto);

       }
       return readingsDto;
    }
}
