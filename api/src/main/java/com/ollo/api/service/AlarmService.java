package com.ollo.api.service;

import java.util.List;

import com.ollo.api.dto.PendingAlarmResponseDto;

public interface AlarmService {
    List<PendingAlarmResponseDto> findPending();
    void acknowledge(Long id, String comment);
}
