package com.Lab4_02.IntroSB.controller.imp;

import com.Lab4_02.IntroSB.controller.PatientController;
import com.Lab4_02.IntroSB.model.Patient;
import com.Lab4_02.IntroSB.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/api/patients")
public class PatientControllerImpl implements PatientController {
    @Autowired
    private PatientService service;


    public List<Patient> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/dob")
    public List<Patient> getByDateRange(@RequestParam String start, @RequestParam String end) {
        LocalDate startDate=LocalDate.parse(start);
        LocalDate endDate=LocalDate.parse(end);
        return service.getByDateRange(startDate,endDate);
    }

    @GetMapping("/department/department")
    public List<Patient> getByAdmittedBy(@PathVariable String department) {
        return service.getByAdmittedBy(department);
    }

    @GetMapping("/status-off")
    public List<Patient> getByEmployeeStatusOff() {
        return service.getByEmployeeStatusOff();
    }
}
