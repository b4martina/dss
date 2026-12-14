package com.example.dss.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class StatsResponse {

        @JsonProperty("average_temperature")
        private Double averageTemperature;

        @JsonProperty("minimum_temperature")
        private Double minimumTemperature;

        @JsonProperty("maximum_temperature")
        private Double maximumTemperature;

        @JsonProperty("average_humidity")
        private Double averageHumidity;

        @JsonProperty("minimum_humidity")
        private Double minimumHumidity;

        @JsonProperty("maximum_humidity")
        private Double maximumHumidity;

}
