package com.example.smartbus.service;

import com.example.smartbus.exception.BusNotFoundException;
import com.example.smartbus.model.Bus;
import com.example.smartbus.repository.BusRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BusService {

    private static final Logger log = LoggerFactory.getLogger(BusService.class);

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    public List<Bus> getAllBuses() {
        log.info("Fetching all buses");
        return busRepository.findAll();
    }

    public Bus getBusById(Long id) {
        log.info("Fetching bus by ID: {}", id);
        return busRepository.findById(id)
                .orElseThrow(() -> new BusNotFoundException("Bus with ID " + id + " not found"));
    }

    public Bus saveBus(Bus bus) {
        log.info("Saving bus: {}", bus.getModel());
        return busRepository.save(bus);
    }

    public void deleteBus(Long id) {
        log.info("Deleting bus with ID: {}", id);
        busRepository.deleteById(id);
    }
}