package com.facilization.conference_demo.controllers;


import com.facilization.conference_demo.enums.TaskStatus;
import com.facilization.conference_demo.model.Task;
import com.facilization.conference_demo.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CREATE TASK in a project + assign user
    @PostMapping("/projects/{projectId}/tasks")
    public Task createTask(
            @PathVariable Long projectId,
            @RequestParam Long userId,
            @Valid @RequestBody Task task) {

        return taskService.createTask(projectId, userId, task);
    }

    // GET TASK BY ID
    @GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    // UPDATE TASK
    @PutMapping("/tasks/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {

        return taskService.updateTask(id, task);
    }

    // DELETE TASK
    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    // GET TASKS DUE TODAY
    @GetMapping("/tasks/due-today")
    public List<Task> getTasksDueToday() {
        return taskService.getTaskDueToday();
    }

    // GET TASKS ASSIGNED TO A USER
    @GetMapping("/users/{userId}/tasks")
    public List<Task> getTasksByUser(@PathVariable Long userId) {
        return taskService.getTaskByUser(userId);
    }

    // GET TASKS BY PROJECT (WITH OPTIONAL STATUS + PAGINATION)
    /*
    @GetMapping("/projects/{projectId}/tasks")
    public Page<Task> getTasksByProject(
            @PathVariable Long projectId,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return taskService.getTasksByProjrct(
                projectId,
                status,
                PageRequest.of(page, size)
        );
    }*/
}