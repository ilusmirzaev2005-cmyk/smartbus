package com.example.smartbus.controller;

import com.example.smartbus.model.Sensor;
import com.example.smartbus.service.SensorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    private static final Logger log = LoggerFactory.getLogger(SensorController.class);

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    // POST /api/sensors
    @PostMapping
    public ResponseEntity<Sensor> addSensor(@RequestBody Sensor sensor) {
        log.info("Received sensor data: {} = {}", sensor.getType(), sensor.getValue());

        // Сохраняем датчик (timestamp проставится автоматически)
        Sensor savedSensor = sensorService.saveSensor(sensor);

        return ResponseEntity.ok(savedSensor);
    }
}