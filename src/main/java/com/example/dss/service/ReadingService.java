package com.example.dss.service;


import com.example.dss.dto.ReadingRequest;
import com.example.dss.dto.ReadingResponse;
import com.example.dss.dto.StatsResponse;
import com.example.dss.model.Reading;
import com.example.dss.repository.ReadingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service

public class ReadingService {

        private final ReadingRepository readingRepository;

        public ReadingService(ReadingRepository readingRepository) {
            this.readingRepository = readingRepository;
        }

        // Receive, validate and save a measurement
        public ReadingResponse saveReading(ReadingRequest request) {

            if (request == null ||
                    request.getTemperature() == null ||
                    request.getHumidity() == null) {

                throw new IllegalArgumentException(
                        "Temperature and humidity are required."
                );
            }

            double temperature = request.getTemperature();
            double humidity = request.getHumidity();

            // Validate temperature
            if (!Double.isFinite(temperature) ||
                    temperature < 0 || temperature > 50) {

                throw new IllegalArgumentException(
                        "Temperature must be between 0 and 50 Celsius."
                );
            }

// Validate humidity
            if (!Double.isFinite(humidity) ||
                    humidity < 20 || humidity > 90) {

                throw new IllegalArgumentException(
                        "Humidity must be between 20 and 90 percent."
                );
            }

            // Generate timestamp automatically
            LocalDateTime currentTime = LocalDateTime.now();

            Reading reading = new Reading(
                    null,
                    temperature,
                    humidity,
                    currentTime
            );

            // Save measurement
            Reading savedReading = readingRepository.save(reading);

            return convertToResponse(savedReading);
        }

        // Retrieve all historical readings
        public List<ReadingResponse> getAllReadings() {

            return readingRepository.findAll()
                    .stream()
                    .map(this::convertToResponse)
                    .toList();
        }

        // Retrieve latest reading
        public ReadingResponse getLatestReading() {

            Reading reading = readingRepository.findLatest()
                    .orElseThrow(() ->
                            new IllegalStateException(
                                    "No sensor readings available."
                            )
                    );

            return convertToResponse(reading);
        }

        // Retrieve statistics
        public StatsResponse getStatistics() {

            Map<String, Object> stats =
                    readingRepository.getStatistics();

            return new StatsResponse(
                    getDouble(stats, "average_temperature"),
                    getDouble(stats, "minimum_temperature"),
                    getDouble(stats, "maximum_temperature"),
                    getDouble(stats, "average_humidity"),
                    getDouble(stats, "minimum_humidity"),
                    getDouble(stats, "maximum_humidity")
            );
        }

        // Convert database Reading into API response DTO
        private ReadingResponse convertToResponse(Reading reading) {

            return new ReadingResponse(
                    reading.getId(),
                    reading.getTemperature(),
                    reading.getHumidity(),
                    reading.getRecordedAt()
            );
        }

        // Handle SQL NULL values when the database is empty
        private Double getDouble(Map<String, Object> stats, String key) {

            Object value = stats.get(key);

            if (value == null) {
                return null;
            }

            return ((Number) value).doubleValue();
        }
    }

