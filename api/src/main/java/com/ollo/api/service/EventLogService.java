package com.ollo.api.service;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.Device;
import com.ollo.api.model.EventType;

import java.util.List;
import java.util.Optional;

public interface EventLogService {
    void log(EventType eventType, String description, AppUser user, Device device);

    List<EventLogResponseDto> getEvents();

}
