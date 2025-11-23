package org.example.domain;

import org.example.enums.ProgramType;

import java.util.UUID;

public class TrainingProgram {
    private UUID id;
    private String name;
    private ProgramType type;
    private int durationHours;

    public TrainingProgram(UUID id, String name, ProgramType type, int durationHours) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.durationHours = durationHours;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProgramType getType() {
        return type;
    }

    public void setType(ProgramType type) {
        this.type = type;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(int durationHours) {
        this.durationHours = durationHours;
    }
}
