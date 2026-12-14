package com.example.dss.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Reading {
    private Long id;
    private double temperature;
    private double humidity;
    private LocalDateTime recordedAt; //or timestamp

}
