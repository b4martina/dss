package com.example.dss.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReadingResponse {


    private Long id;

    private double temperature;

    private double humidity;

    @JsonProperty("recorded_at")
    private LocalDateTime recordedAt;

}
