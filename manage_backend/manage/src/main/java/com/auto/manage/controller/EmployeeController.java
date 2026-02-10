package com.auto.manage.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auto.manage.model.Employee;
import com.auto.manage.services.EmployeeService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*") // allow Angular frontend to access
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ==========================
    // CREATE EMPLOYEE
    // ==========================
    @PostMapping("/{departmentId}")
    public Employee create(@RequestBody Employee employee,
                           @PathVariable Long departmentId) {
        return employeeService.create(employee, departmentId);
    }

    // ==========================
    // READ ALL EMPLOYEES
    // ==========================
    @GetMapping
    public List<Employee> getAll() {
        return employeeService.getAll();
    }

    // ==========================
    // READ SINGLE EMPLOYEE BY ID
    // ==========================
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    // ==========================
    // UPDATE EMPLOYEE
    // ==========================
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id,
                           @RequestBody Employee employee) {
        return employeeService.update(id, employee);
    }

    // ==========================
    // DELETE EMPLOYEE
    // ==========================
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.delete(id);
    }

    // ==========================
    // FILTER EMPLOYEES BY DEPARTMENT
    // ==========================
    @GetMapping("/department/{departmentId}")
    public List<Employee> byDepartment(@PathVariable Long departmentId) {
        return employeeService.getByDepartment(departmentId);
    }
}
