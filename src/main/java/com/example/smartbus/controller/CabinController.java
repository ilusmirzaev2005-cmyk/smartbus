package com.example.smartbus.controller;

import com.example.smartbus.dto.ModeSettingsDTO;
import com.example.smartbus.exception.BusNotFoundException;
import com.example.smartbus.model.*;
import com.example.smartbus.service.BusService;
import com.example.smartbus.service.ModeService;
import com.example.smartbus.service.SensorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cabin")
public class CabinController {

    private final BusService busService;
    private final SensorService sensorService;
    private final ModeService modeService;

    public CabinController(BusService busService, SensorService sensorService, ModeService modeService) {
        this.busService = busService;
        this.sensorService = sensorService;
        this.modeService = modeService;
    }

    // GET /api/cabin/status?busId=1
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getCabinStatus(@RequestParam Long busId) {
        Bus bus = busService.getBusById(busId); // теперь выбрасывает исключение, если не найден

        List<Sensor> sensors = sensorService.getSensorsByBusId(busId);
        var modeOpt = modeService.getModeByType(bus.getMode());

        Map<String, Object> response = new HashMap<>();
        response.put("busId", busId);
        response.put("mode", bus.getMode());

        Map<String, Double> sensorValues = sensors.stream()
                .collect(Collectors.toMap(
                        s -> s.getType().name(),
                        Sensor::getValue,
                        (v1, v2) -> v1
                ));
        response.put("sensors", sensorValues);

        if (modeOpt.isPresent()) {
            Mode mode = modeOpt.get();
            Map<String, Object> targets = new HashMap<>();
            targets.put("temp", mode.getTargetTemp());
            targets.put("humidity", mode.getTargetHumidity());
            targets.put("co2", mode.getTargetCo2());
            targets.put("music", mode.getMusicType());
            response.put("targets", targets);
        }

        return ResponseEntity.ok(response);
    }

    // PUT /api/mode/settings
    @PutMapping("/mode/settings")
    public ResponseEntity<?> updateModeSettings(@RequestBody ModeSettingsDTO dto) {
        if (dto.getModeType() == null || dto.getTargets() == null) {
            return ResponseEntity.badRequest().build();
        }
        modeService.saveModeFromDto(dto);
        return ResponseEntity.ok().build();
    }
}