package com.auto.manage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.auto.manage.model.Department;
import com.auto.manage.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // CREATE
    public Department create(Department department) {
        if (departmentRepository.existsByName(department.getName())) {
            throw new RuntimeException("Department already exists");
        }
        return departmentRepository.save(department);
    }

    // READ ALL
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    // READ BY ID
    public Department getById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    // UPDATE
    public Department update(Long id, Department updated) {
        Department dept = getById(id);
        dept.setName(updated.getName());
        return departmentRepository.save(dept);
    }

    // DELETE
    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}