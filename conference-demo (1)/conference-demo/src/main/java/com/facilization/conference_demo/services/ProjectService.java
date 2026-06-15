package com.facilization.conference_demo.services;

import com.facilization.conference_demo.model.Project;
import com.facilization.conference_demo.model.Users;
import com.facilization.conference_demo.repositories.ProjectRepository;
import com.facilization.conference_demo.repositories.UserRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    // CREATE project
    public Project createProject(Long userId, Project project) {

        Users owner = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        project.setOwner(owner);

        return projectRepository.save(project);
    }

    // GET by ID
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    // GET all
    public Page<Project> getAllProjects(Pageable pageable) {
        return projectRepository.findAll(pageable);
    }

    // UPDATE
    public Project updateProject(Long id, Project updated) {
        Project project = getProjectById(id);

        project.setName(updated.getName());
        project.setDescription(updated.getDescription());

        return projectRepository.save(project);
    }

    // DELETE
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}