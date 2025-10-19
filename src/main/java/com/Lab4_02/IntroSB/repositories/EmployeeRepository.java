package com.Lab4_02.IntroSB.repositories;

import com.Lab4_02.IntroSB.model.Employee;
import com.Lab4_02.IntroSB.model.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByStatus(EmployeeStatus status);
    List<Employee> findByDepartment(String department);

}
