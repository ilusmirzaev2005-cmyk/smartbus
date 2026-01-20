package com.example.smartbus.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title; // например: "READ_SENSORS", "UPDATE_MODE"
}