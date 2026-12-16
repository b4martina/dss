package com.example.dss.controller;


import com.example.dss.dto.StatsResponse;
import com.example.dss.service.ReadingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StatsController {

    private final ReadingService readingService;

    public StatsController(ReadingService readingService) {
        this.readingService = readingService;
    }

    // GET method to retrieve temperature and humidity statistics
    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> getStatistics() {

        return ResponseEntity.ok(
                readingService.getStatistics()
        );
    }
}
