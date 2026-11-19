package com.ollo.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ollo.api.dto.EventLogResponseDto;
import com.ollo.api.service.EventLogService;

@RestController
@RequestMapping("/api/events")
public class EventLogController {

    private final EventLogService eventLogService;

    public EventLogController(EventLogService eventLogService) {
        this.eventLogService = eventLogService;
    }


    @GetMapping()
    public List<EventLogResponseDto> get() {
      return  eventLogService.getEvents();
    }



}
