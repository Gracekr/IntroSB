package com.Lab4_02.IntroSB.controller;

import com.Lab4_02.IntroSB.model.Employee;
import com.Lab4_02.IntroSB.model.EmployeeStatus;

import java.util.List;

public interface EmployeeController {
    List<Employee> getAll();
    Employee getById(Long id);
    List<Employee> getByStatus (EmployeeStatus status);
    List<Employee> getByDepartment (String department);
}
