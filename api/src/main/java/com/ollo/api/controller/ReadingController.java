package com.ollo.api.controller;

import com.ollo.api.dto.LatestReadingResponseDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.service.LatestReadingServiceImpl;
import com.ollo.api.service.ReadingServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {
    private final ReadingServiceImpl readingService;
    private final LatestReadingServiceImpl latestReadingService;

    public ReadingController(ReadingServiceImpl readingService, LatestReadingServiceImpl latestReadingService) {
        this.readingService = readingService;
        this.latestReadingService = latestReadingService;
    }

    @PostMapping
    public ResponseEntity<Void> ingest(@Valid @RequestBody ReadingRequestDto dto) {
        readingService.ingest(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/latest")
    public ResponseEntity<List<LatestReadingResponseDto>> getLatestReadings() {
        List<LatestReadingResponseDto> response = latestReadingService.findLatest();
        return ResponseEntity.ok(response);
    }
}
