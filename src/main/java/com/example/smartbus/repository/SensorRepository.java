package com.example.smartbus.repository;

import com.example.smartbus.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long> {
    List<Sensor> findTopByBusIdOrderByTimestampDesc(Long busId);
}