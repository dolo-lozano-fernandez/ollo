package com.ollo.api.controller;

import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.service.ReadingServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {
    private final ReadingServiceImpl readingService;

    public ReadingController(ReadingServiceImpl readingService){
        this.readingService = readingService;
    }

    @PostMapping
    public ResponseEntity<Void> ingest(@Valid @RequestBody ReadingRequestDto dto) {
        readingService.ingest(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
