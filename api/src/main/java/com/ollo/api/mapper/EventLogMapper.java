package com.ollo.api.mapper;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.model.EventLog;
import org.springframework.stereotype.Component;

@Component
public class EventLogMapper {

    public EventLogResponseDto toDto(EventLog eventLog) {
        String username = eventLog.getUser() != null ? eventLog.getUser().getUserName() : null;
        String deviceName = eventLog.getDevice() != null ? eventLog.getDevice().getName() : null;

        return new EventLogResponseDto(
                eventLog.getId(),
                eventLog.getOccurredAt(),
                eventLog.getEventType(),
                eventLog.getDescription(),
                username,
                deviceName
        );
    }
}