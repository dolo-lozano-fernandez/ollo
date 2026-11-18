package com.ollo.api.service;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.mapper.EventLogMapper;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.Device;
import com.ollo.api.model.EventLog;
import com.ollo.api.model.EventType;
import com.ollo.api.repository.EventLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventLogServiceImpl implements EventLogService{

    private final EventLogRepository eventLogRepository;
    private final EventLogMapper eventLogMapper;

    public EventLogServiceImpl(EventLogRepository eventLogRepository, EventLogMapper eventLogMapper) {
        this.eventLogRepository = eventLogRepository;
        this.eventLogMapper = eventLogMapper;
    }

    @Override
    public void log(EventType eventType, String description, AppUser user, Device device) {

        EventLog eventLog = new EventLog(Instant.now(),eventType,description,user,device);
        eventLogRepository.save(eventLog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventLogResponseDto> getEvents() {
       List<EventLog> eventLogList = eventLogRepository.findAllByOrderByOccurredAtDesc();
        List<EventLogResponseDto> eventLogResponseDtoList = new ArrayList<>();
               for(EventLog eventLog:eventLogList){
                   eventLogResponseDtoList.add(eventLogMapper.toDto(eventLog));
               }
return eventLogResponseDtoList;
    }
}
