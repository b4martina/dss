package com.example.dss.controller;

import com.example.dss.dto.ReadingRequest;
import com.example.dss.dto.ReadingResponse;
import com.example.dss.service.ReadingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {

    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    // POST: Receive and save sensor measurements
    @PostMapping
    public ResponseEntity<ReadingResponse> saveReading(
            @RequestBody ReadingRequest request) {

        ReadingResponse response =
                readingService.saveReading(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET: Retrieve all historical readings
    @GetMapping
    public ResponseEntity<List<ReadingResponse>> getAllReadings() {

        return ResponseEntity.ok(
                readingService.getAllReadings()
        );
    }

    // GET: Retrieve the latest reading
    @GetMapping("/latest")
    public ResponseEntity<ReadingResponse> getLatestReading() {

        return ResponseEntity.ok(
                readingService.getLatestReading()
        );
    }
}
