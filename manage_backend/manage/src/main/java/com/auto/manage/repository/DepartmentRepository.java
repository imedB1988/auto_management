package com.auto.manage.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.auto.manage.model.Department;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // Find by exact name
    Optional<Department> findByName(String name);

    // Check existence (useful before create)
    boolean existsByName(String name);
}

