package com.Lab4_02.IntroSB.controller.imp;

import com.Lab4_02.IntroSB.controller.EmployeeController;
import com.Lab4_02.IntroSB.model.Employee;
import com.Lab4_02.IntroSB.model.EmployeeStatus;
import com.Lab4_02.IntroSB.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeControllerImpl implements EmployeeController {
    @Autowired
    private EmployeeService service;

    @Override
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/status/{status}")
    public List<Employee> getByStatus(@PathVariable EmployeeStatus status) {
        return service.getByStatus(status);
    }

    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(@PathVariable String department) {
        return service.getByDepartment(department);
    }


}
