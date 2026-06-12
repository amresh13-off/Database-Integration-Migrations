package com.example.employee.repository;

import com.example.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartment(String department);

    List<Employee> findByLastName(String lastName);

    java.util.Optional<Employee> findByEmail(String email);

    List<Employee> findByDepartmentOrderByLastNameAsc(String department);
}
