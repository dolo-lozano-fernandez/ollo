package com.ollo.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ollo.api.dto.AcknowledgeAlarmRequestDto;
import com.ollo.api.dto.PendingAlarmResponseDto;
import com.ollo.api.service.AlarmService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alarms")
public class AlarmController {

    private final AlarmService alarmService;

    public AlarmController(AlarmService alarmService) {
        this.alarmService = alarmService;
    }

    @GetMapping("/pending")
    public ResponseEntity<List<PendingAlarmResponseDto>> findPending() {
        List<PendingAlarmResponseDto> alarms = alarmService.findPending();
        return ResponseEntity.ok(alarms);
    }

    @PostMapping("/{id}/acknowledge")
    public ResponseEntity<Void> acknowledge(@PathVariable Long id, @RequestBody @Valid AcknowledgeAlarmRequestDto dto){
        alarmService.acknowledge(id, dto.getComment());
        return ResponseEntity.noContent().build();

    }
}
