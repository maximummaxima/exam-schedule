package org.example.service;

import org.example.domain.Specialty;
import org.example.domain.TrainingProgram;
import org.example.enums.ProgramType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ProgramManagementService {
    private List<TrainingProgram> additionalPrograms;
    private List<Specialty> specialties;

    public ProgramManagementService() {
        this.additionalPrograms = new ArrayList<>();
        this.specialties = new ArrayList<>();
    }

    public TrainingProgram getBaseProgramForSpecialty(Specialty specialty) {
        return specialty != null ? specialty.getBaseProgram() : null; //TODO: null заменить на exception
    }

    public List<TrainingProgram> getAdditionalPrograms() {
        return new ArrayList<>(additionalPrograms);
    }

    public TrainingProgram createCustomProgram(UUID id, String name, int durationHours) {
        TrainingProgram program = new TrainingProgram(id, name, ProgramType.CUSTOM, durationHours);
        additionalPrograms.add(program);

        return program;
    }

    public void addSpecialty(Specialty specialty) {
        specialties.add(specialty);
    }

    public Specialty findSpecialtyById(UUID specialtyId) {
        for (Specialty specialty : specialties) {
            if (specialty.getId().equals(specialtyId)) {
                return specialty;
            }
        }

        return null; //TODO: null заменить на exception
    }

    public void addAdditionalProgram(TrainingProgram program) {
        if (program.getType() == ProgramType.ADDITIONAL) {
            additionalPrograms.add(program);
        }
    }
}
