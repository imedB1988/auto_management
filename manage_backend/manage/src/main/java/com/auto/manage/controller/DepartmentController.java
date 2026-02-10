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

import com.auto.manage.model.Department;
import com.auto.manage.services.DepartmentService;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin("*") // Allow Angular frontend requests
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // ==========================
    // CREATE DEPARTMENT
    // ==========================
    @PostMapping
    public Department create(@RequestBody Department department) {
        return departmentService.create(department);
    }

    // ==========================
    // READ ALL DEPARTMENTS
    // ==========================
    @GetMapping
    public List<Department> getAll() {
        return departmentService.getAll();
    }

    // ==========================
    // READ SINGLE DEPARTMENT BY ID
    // ==========================
    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return departmentService.getById(id);
    }

    // ==========================
    // UPDATE DEPARTMENT
    // ==========================
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id,
                             @RequestBody Department department) {
        return departmentService.update(id, department);
    }

    // ==========================
    // DELETE DEPARTMENT
    // ==========================
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        departmentService.delete(id);
    }
}

