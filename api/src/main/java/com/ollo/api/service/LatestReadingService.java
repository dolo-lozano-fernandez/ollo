package com.ollo.api.service;

import com.ollo.api.dto.LatestReadingResponseDto;

import java.util.List;

public interface LatestReadingService {
    List<LatestReadingResponseDto> findLatest();
}
