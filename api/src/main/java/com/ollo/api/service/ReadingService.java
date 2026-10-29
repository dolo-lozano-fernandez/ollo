package com.ollo.api.service;

import com.ollo.api.dto.ReadingRequestDto;

public interface ReadingService {
    void ingest(ReadingRequestDto dto);
}
