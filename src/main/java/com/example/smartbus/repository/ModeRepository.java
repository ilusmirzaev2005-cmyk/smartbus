package com.example.smartbus.repository;

import com.example.smartbus.model.Mode;
import com.example.smartbus.model.ModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ModeRepository extends JpaRepository<Mode, Long> {
    Optional<Mode> findByModeType(ModeType modeType);
}