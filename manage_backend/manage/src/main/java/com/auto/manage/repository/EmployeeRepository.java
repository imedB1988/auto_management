package com.auto.manage.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.auto.manage.model.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employees by department
    List<Employee> findByDepartmentId(Long departmentId);

    // Search by name (optional but useful)
    List<Employee> findByFullNameContainingIgnoreCase(String fullName);
}

