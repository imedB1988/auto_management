package com.auto.manage.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.auto.manage.model.Task;
import com.auto.manage.model.TaskPriority;
import com.auto.manage.model.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);
}

