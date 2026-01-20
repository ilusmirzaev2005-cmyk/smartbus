package com.example.smartbus.dto;

import com.example.smartbus.model.SensorType;
import lombok.Data;

@Data
public class SensorTargetDTO {
    private SensorType sensorType;
    private Double value;
}