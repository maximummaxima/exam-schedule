package org.example.domain;

import org.example.enums.ExamStatus;

import java.time.LocalDate;
import java.util.UUID;

public class Exam {
    private UUID id;
    private Employee employee;
    private TrainingProgram program;
    private LocalDate scheduledDate;
    private ExamStatus status;

    public Exam(UUID id, Employee employee, TrainingProgram program, LocalDate scheduledDate) {
        this.id = id;
        this.employee = employee;
        this.program = program;
        this.scheduledDate = scheduledDate;
        this.status = ExamStatus.SCHEDULED;
    }

    // переназначаем дату экзамена
    public void reschedule(LocalDate newDate) {
        this.scheduledDate = newDate;
        this.status = ExamStatus.RESCHEDULED;
    }

    // экзамен сдан
    public void complete() {
        this.status = ExamStatus.COMPLETED;
    }

    // экзамен отменен
    public void cancel() {
        this.status = ExamStatus.CANCELLED;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public TrainingProgram getProgram() {
        return program;
    }

    public void setProgram(TrainingProgram program) {
        this.program = program;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }
    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public ExamStatus getStatus() {
        return status;
    }

    public void setStatus(ExamStatus status) {
        this.status = status;
    }
}
