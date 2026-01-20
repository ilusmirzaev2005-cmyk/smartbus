package com.example.smartbus.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Mode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ModeType modeType;

    @Enumerated(EnumType.STRING)
    private MusicType musicType;

    private Double targetTemp;
    private Double targetHumidity;
    private Double targetCo2;
}