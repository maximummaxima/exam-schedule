package org.example.service;

import org.example.domain.Employee;
import org.example.domain.Specialty;
import org.example.domain.TrainingProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EmployeeService {
    private List<Employee> employees;
    private ProgramManagementService programService;

    public EmployeeService(ProgramManagementService programService) {
        this.employees = new ArrayList<>();
        this.programService = programService;
    }

    public Employee createEmployee(UUID id, String fullName) {
        Employee employee = new Employee(id, fullName);
        employees.add(employee);

        return employee;
    }

    public void assignSpecialty(UUID employeeId, UUID specialtyId) {
        Employee employee = findEmployeeById(employeeId);
        Specialty specialty = programService.findSpecialtyById(specialtyId);

        if (employee != null && specialty != null) {
            employee.assignSpecialty(specialty);
        }
    }

    public void addProgramToEmployee(UUID employeeId, UUID programId) {
        Employee employee = findEmployeeById(employeeId);

        // TODO: после замены на exception заменить на обработку тру-кэтч
        if (employee != null) {
            // Поиск программы среди дополнительных
            List<TrainingProgram> programs = programService.getAdditionalPrograms();

            for (TrainingProgram program : programs) {
                if (program.getId().equals(programId)) {
                    employee.addProgram(program);
                }
            }


        }
    }

    public void addCustomProgramToEmployee(UUID employeeId, UUID programId, String programName, int durationHours) {
        Employee employee = findEmployeeById(employeeId);

        if (employee != null) {
            TrainingProgram program = programService.createCustomProgram(
                    programId, programName, durationHours);
            employee.addProgram(program);
        }
    }

    private Employee findEmployeeById(UUID employeeId) {
        for (Employee employee : employees) {
            if (employee.getId().equals(employeeId)) {
                return employee;
            }
        }

        return null; //TODO: null заменить на exception
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
}
