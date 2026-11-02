package com.ollo.api.service;

import com.ollo.api.dto.ReadingRequestDto;

import jakarta.validation.Valid;

public interface ReadingService {
    void ingest(@Valid ReadingRequestDto dto);
}
