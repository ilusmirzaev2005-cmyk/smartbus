package com.example.smartbus.service;

import com.example.smartbus.model.Sensor;
import com.example.smartbus.repository.SensorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SensorService {

    private static final Logger log = LoggerFactory.getLogger(SensorService.class);

    private final SensorRepository sensorRepository;

    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    public List<Sensor> getSensorsByBusId(Long busId) {
        log.info("Fetching sensors for bus ID: {}", busId);
        return sensorRepository.findTopByBusIdOrderByTimestampDesc(busId);
    }

    public Sensor saveSensor(Sensor sensor) {
        sensor.setTimestamp(LocalDateTime.now());
        log.info("Saving sensor: {} = {}", sensor.getType(), sensor.getValue());
        return sensorRepository.save(sensor);
    }
}