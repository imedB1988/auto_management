package com.auto.manage.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.auto.manage.model.Task;
import com.auto.manage.model.TaskPriority;
import com.auto.manage.model.TaskStatus;
import com.auto.manage.services.TaskService;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/{employeeId}")
    public Task create(@RequestBody Task task,
                       @PathVariable Long employeeId) {
        return taskService.createTask(task, employeeId);
    }

    @GetMapping("/filter")
    public List<Task> filter(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority) {
        return taskService.filter(status, priority);
    }
}
