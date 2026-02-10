package com.auto.manage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.auto.manage.model.Employee;
import com.auto.manage.model.Task;
import com.auto.manage.model.TaskPriority;
import com.auto.manage.model.TaskStatus;
import com.auto.manage.repository.EmployeeRepository;
import com.auto.manage.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final EmployeeRepository employeeRepository;

    public TaskService(TaskRepository taskRepository,
                       EmployeeRepository employeeRepository) {
        this.taskRepository = taskRepository;
        this.employeeRepository = employeeRepository;
    }

    public Task createTask(Task task, Long employeeId) {
        Employee emp = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        task.setEmployee(emp);
        return taskRepository.save(task);
    }

    public List<Task> filter(TaskStatus status, TaskPriority priority) {
        if (status != null && priority != null)
            return taskRepository.findByStatusAndPriority(status, priority);
        if (status != null)
            return taskRepository.findByStatus(status);
        if (priority != null)
            return taskRepository.findByPriority(priority);
        return taskRepository.findAll();
    }
}

