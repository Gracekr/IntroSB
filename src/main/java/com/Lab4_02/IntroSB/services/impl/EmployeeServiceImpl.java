package com.Lab4_02.IntroSB.services.impl;

import com.Lab4_02.IntroSB.model.Employee;
import com.Lab4_02.IntroSB.model.EmployeeStatus;
import com.Lab4_02.IntroSB.repositories.EmployeeRepository;
import com.Lab4_02.IntroSB.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository repository;

    @Override
    public List<Employee> getAll() {
        return repository.findAll();
    }

    @Override
    public Employee getById(Long id) {
        return repository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));
    }

    @Override
    public List<Employee> getByStatus(EmployeeStatus status) {
        return repository.findByStatus(status);
    }

    @Override
    public List<Employee> getByDepartment(String department) {
        return repository.findByDepartment(department);
    }
}
