package org.example.domain;

import java.time.LocalDate;
import java.util.*;

/*
 * Рабочее рассписание - табель
 */
public class WorkSchedule {
    private UUID id;
    private Map<LocalDate, WorkDay> schedule;
    private List<LocalDate> workingDays;

    public WorkSchedule(UUID id) {
        this.id = id;
        this.schedule = new HashMap<>();
        this.workingDays = new ArrayList<>();
    }

    public void addWorkDay(WorkDay workDay) {
        schedule.put(workDay.getDate(), workDay);

        if (workDay.isWorkingDay()) {
            workingDays.add(workDay.getDate());
        }
    }

    public List<LocalDate> getWorkingDaysInPeriod(LocalDate startDate, LocalDate endDate) {
        List<LocalDate> result = new ArrayList<>();

        /*
         * LocalDate date = startDate; — инициализируем переменную date, присваивая ей значение startDate;
         * !date.isAfter(endDate) — цикл будет продолжаться, пока date не станет позже endDate;
         * date = date.plusDays(1) — в каждой итерации увеличение даты на один день;
         */
        for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
            WorkDay workDay = schedule.get(date);

            if (workDay != null && workDay.isWorkingDay()) {
                result.add(date);
            }
        }

        return result;
    }

    public WorkDay getWorkDay(LocalDate date) {
        return schedule.get(date);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Map<LocalDate, WorkDay> getSchedule() {
        return schedule;
    }

    public List<LocalDate> getWorkingDays() {
        return workingDays;
    }
}
