package com.Lab4_02.IntroSB.services.impl;

import com.Lab4_02.IntroSB.model.EmployeeStatus;
import com.Lab4_02.IntroSB.model.Patient;
import com.Lab4_02.IntroSB.repositories.PatientRepository;
import com.Lab4_02.IntroSB.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientRepository repository;

    @Override
    public List<Patient> getAll() {
        return repository.findAll();
    }

    @Override
    public Patient getById(Long id) {
        return repository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Patient not found."));
    }

    @Override
    public List<Patient> getByDateRange(LocalDate start, LocalDate end) {
        return repository.findByDateOfBirthBetween(start, end);
    }

    @Override
    public List<Patient> getByAdmittedBy(String department) {
        return repository.findByAdmittedByDepartment(department);
    }

    @Override
    public List<Patient> getByEmployeeStatusOff() {
        return repository.findByAdmittedByStatus(EmployeeStatus.OFF);
    }


}
