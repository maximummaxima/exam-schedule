package org.example.domain;

import org.example.enums.WorkDayType;
import java.time.LocalDate;

/*
 * Класс описывает день, дату, его тип и количество рабочих часов, если этот день является рабочим
 */
public class WorkDay {
    private LocalDate date;
    private WorkDayType type;
    private int hours;

    public WorkDay(LocalDate date, WorkDayType type, int hours) {
        this.date = date;
        this.type = type;
        this.hours = hours;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public WorkDayType getType() {
        return type;
    }

    public void setType(WorkDayType type) {
        this.type = type;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public boolean isWorkingDay() {
        return type == WorkDayType.WORKING;
    }
}
