package com.example.smartbus.dto;

import com.example.smartbus.model.ModeType;
import com.example.smartbus.model.MusicType;
import lombok.Data;
import java.util.List;

@Data
public class ModeSettingsDTO {
    private ModeType modeType;
    private MusicType musicType;
    private List<SensorTargetDTO> targets;
}