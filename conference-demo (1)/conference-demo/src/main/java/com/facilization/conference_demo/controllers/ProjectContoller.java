package com.facilization.conference_demo.controllers;


import com.facilization.conference_demo.model.Project;
import com.facilization.conference_demo.services.ProjectService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectContoller {

    private final ProjectService projectService;

    public ProjectContoller(ProjectService projectService) {
        this.projectService = projectService;
    }

    // CREATE PROJECT
    @PostMapping
    public Project createProject(
            @RequestParam Long userId,
            @Valid @RequestBody Project project) {

        return projectService.createProject(userId, project);
    }

    // GET PROJECT BY ID
    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    // GET ALL PROJECTS (WITH PAGINATION)
    @GetMapping
    public Page<Project> getAllProjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return projectService.getAllProjects(
                PageRequest.of(page, size)
        );
    }

    // UPDATE PROJECT
    @PutMapping("/{id}")
    public Project updateProject(
            @PathVariable Long id,
            @Valid @RequestBody Project project) {

        return projectService.updateProject(id, project);
    }

    // DELETE PROJECT
    @DeleteMapping("/{id}")
    public void deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
    }
}
