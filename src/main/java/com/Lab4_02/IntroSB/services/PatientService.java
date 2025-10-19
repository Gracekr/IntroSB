package com.Lab4_02.IntroSB.services;

import com.Lab4_02.IntroSB.model.EmployeeStatus;
import com.Lab4_02.IntroSB.model.Patient;

import java.time.LocalDate;
import java.util.List;

public interface PatientService {
    List<Patient> getAll();
    Patient getById(Long id);
    List<Patient> getByDateRange(LocalDate start, LocalDate end);
    List<Patient> getByAdmittedBy(String Department);
    List<Patient> getByEmployeeStatusOff();

}
