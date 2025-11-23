package org.example.domain;

import org.example.enums.ProgramType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Employee {
    private UUID id;
    private String fullName;
    private Specialty specialty;
    private WorkSchedule workSchedule;
    private List<TrainingProgram> programs;
    private Exam exam;

    public Employee(UUID id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.programs = new ArrayList<>();
    }

    public void assignSpecialty(Specialty specialty) {
        this.specialty = specialty;

        // автоматически добавляем базовую программу обучения при назначении специальности
        if (specialty != null && specialty.getBaseProgram() != null) {
            addProgram(specialty.getBaseProgram());
        }
    }

    public void addProgram(TrainingProgram program) {
        if (!programs.contains(program)) {
            programs.add(program);
        }
    }

    public void removeProgram(TrainingProgram program) {
        programs.remove(program);
    }

    public TrainingProgram getBaseProgram() {
        for (TrainingProgram program : programs) {
            if (program.getType() == ProgramType.BASE) {
                return program;
            }
        }

        return null; //TODO: null заменить на exception
    }

    public List<TrainingProgram> getAdditionalPrograms() {
        List<TrainingProgram> additionalPrograms = new ArrayList<>();

        for (TrainingProgram program : programs) {
            if (program.getType() == ProgramType.ADDITIONAL || program.getType() == ProgramType.CUSTOM) {
                additionalPrograms.add(program);
            }
        }

        return additionalPrograms;
    }

    public UUID getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String name) {
        this.fullName = fullName;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public WorkSchedule getWorkSchedule() {
        return workSchedule;
    }

    public void setWorkSchedule(WorkSchedule workSchedule) {
        this.workSchedule = workSchedule;
    }

    public List<TrainingProgram> getPrograms() {
        return programs;
    }

    public void setPrograms(List<TrainingProgram> programs) {
        this.programs = programs;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }
}
