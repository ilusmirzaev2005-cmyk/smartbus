package com.example.smartbus.controller;

import com.example.smartbus.model.Bus;
import com.example.smartbus.service.BusService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    private static final Logger log = LoggerFactory.getLogger(BusController.class);

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    // GET /api/buses
    @GetMapping
    public List<Bus> getAllBuses() {
        log.info("Fetching all buses");
        return busService.getAllBuses();
    }

    // POST /api/buses
    @PostMapping
    public ResponseEntity<Bus> createBus(@RequestBody Bus bus) {
        log.info("Creating new bus: {}", bus.getModel());
        Bus savedBus = busService.saveBus(bus);
        return ResponseEntity.ok(savedBus);
    }

    // GET /api/buses/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable Long id) {
        log.info("Fetching bus by ID: {}", id);
        Bus bus = busService.getBusById(id);
        return ResponseEntity.ok(bus);
    }

    // DELETE /api/buses/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBus(@PathVariable Long id) {
        log.info("Deleting bus with ID: {}", id);
        busService.deleteBus(id);
        return ResponseEntity.noContent().build();
    }
}