package com.Lab4_02.IntroSB.repositories;

import com.Lab4_02.IntroSB.model.EmployeeStatus;
import com.Lab4_02.IntroSB.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByDateOfBirthBetween(LocalDate start, LocalDate end);
        List<Patient> findByAdmittedByDepartment(String department);
    List<Patient> findByAdmittedByStatus(EmployeeStatus status);
}
