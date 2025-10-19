package com.Lab4_02.IntroSB.controller;

import com.Lab4_02.IntroSB.model.Patient;

import java.util.List;

public interface PatientController {
    List<Patient> getAll();
    Patient getById(Long id);
    List<Patient> getByDateRange(String start, String end);
    List<Patient> getByAdmittedBy(String department);
    List<Patient> getByEmployeeStatusOff();
}
