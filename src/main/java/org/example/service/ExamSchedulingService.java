package org.example.service;

import org.example.domain.Employee;
import org.example.domain.Exam;
import org.example.domain.TrainingProgram;
import org.example.domain.WorkSchedule;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class ExamSchedulingService {
    private static final int DEFAULT_EXAM_DAYS_AFTER = 30; // Экзамен через 30 дней

    public Exam calculateExamDate(Employee employee, TrainingProgram program) {
        if (employee == null || program == null || employee.getWorkSchedule() == null) {
            return null;
        }

        WorkSchedule schedule = employee.getWorkSchedule();
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(DEFAULT_EXAM_DAYS_AFTER * 2);

        List<LocalDate> workingDays = schedule.getWorkingDaysInPeriod(startDate, endDate);

        // выбираем дату экзамена как N-й рабочий день
        int examDayIndex = Math.min(DEFAULT_EXAM_DAYS_AFTER, workingDays.size()) - 1;
        if (examDayIndex >= 0) {
            LocalDate examDate = workingDays.get(examDayIndex);
            UUID examId = UUID.randomUUID();
            Exam exam = new Exam(examId, employee, program, examDate);
            employee.setExam(exam);
            return exam;
        }

        return null;
    }

    public void rescheduleExam(UUID examId, LocalDate newDate) {

    }

    public void recalculateAllExamsForMonth(LocalDate month) {

    }
}
