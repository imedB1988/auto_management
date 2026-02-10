package com.auto.manage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.auto.manage.model.Department;
import com.auto.manage.model.Employee;
import com.auto.manage.repository.DepartmentRepository;
import com.auto.manage.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // CREATE
    public Employee create(Employee employee, Long departmentId) {
        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        employee.setDepartment(dept);
        return employeeRepository.save(employee);
    }

    // READ ALL
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    // READ BY ID
    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // UPDATE
    public Employee update(Long id, Employee updated) {
        Employee emp = getById(id);
        emp.setFullName(updated.getFullName());
        return employeeRepository.save(emp);
    }

    // DELETE
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    // EXTRA: by department
    public List<Employee> getByDepartment(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }
}