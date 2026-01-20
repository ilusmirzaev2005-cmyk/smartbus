package com.example.smartbus.service;

import com.example.smartbus.dto.ModeSettingsDTO;
import com.example.smartbus.dto.SensorTargetDTO;
import com.example.smartbus.model.Mode;
import com.example.smartbus.model.ModeType;
import com.example.smartbus.model.SensorType;
import com.example.smartbus.repository.ModeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ModeService {

    private static final Logger log = LoggerFactory.getLogger(ModeService.class);

    private final ModeRepository modeRepository;

    public ModeService(ModeRepository modeRepository) {
        this.modeRepository = modeRepository;
    }

    public Optional<Mode> getModeByType(ModeType modeType) {
        log.info("Fetching mode by type: {}", modeType);
        return modeRepository.findByModeType(modeType);
    }

    public Mode saveModeFromDto(ModeSettingsDTO dto) {
        log.info("Saving mode settings for mode: {}", dto.getModeType());
        Mode mode = new Mode();
        mode.setModeType(dto.getModeType());
        mode.setMusicType(dto.getMusicType());

        for (SensorTargetDTO target : dto.getTargets()) {
            switch (target.getSensorType()) {
                case TEMP:
                    mode.setTargetTemp(target.getValue());
                    break;
                case HUMIDITY:
                    mode.setTargetHumidity(target.getValue());
                    break;
                case CO2:
                    mode.setTargetCo2(target.getValue());
                    break;
                case LIGHT:
                    break;
            }
        }

        return modeRepository.save(mode);
    }
}