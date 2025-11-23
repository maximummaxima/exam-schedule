package org.example.domain;

import java.util.UUID;

public class Specialty {
    private UUID id;
    private String name;
    private TrainingProgram baseProgram;

    public Specialty(UUID id, String name, TrainingProgram baseProgram) {
        this.id = id;
        this.name = name;
        this.baseProgram = baseProgram;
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

    public TrainingProgram getBaseProgram() {
        return baseProgram;
    }

    public void setBaseProgram(TrainingProgram baseProgram) {
        this.baseProgram = baseProgram;
    }
}
