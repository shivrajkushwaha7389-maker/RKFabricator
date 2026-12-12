
package com.rkfabricator.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rkfabricator.entity.Project;
import com.rkfabricator.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Get project by ID
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    // Add new project
    public Project addProject(Project project) {
        validateProject(project);
        return projectRepository.save(project);
    }

    // Update project
    public Project updateProject(Long id, Project updatedProject) {

        Project existing = getProjectById(id);

        validateProject(updatedProject);

        existing.setTitle(updatedProject.getTitle());
        existing.setCategory(updatedProject.getCategory());
        existing.setClientName(updatedProject.getClientName());
        existing.setLocation(updatedProject.getLocation());
        existing.setStartDate(updatedProject.getStartDate());
        existing.setExpectedEndDate(updatedProject.getExpectedEndDate());
        existing.setStatus(updatedProject.getStatus());
        existing.setProgress(updatedProject.getProgress());
        existing.setDescription(updatedProject.getDescription());

        return projectRepository.save(existing);
    }

    // Delete project
    @Transactional
    public void deleteProject(Long id) {
        Project project = getProjectById(id);
        projectRepository.delete(project);
    }

    // Validate project details
    private void validateProject(Project project) {

        if (project.getTitle() == null || project.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Project title is required");
        }

        if (project.getCategory() == null || project.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException("Project category is required");
        }

        if (project.getStatus() == null) {
            project.setStatus("UPCOMING");
        }

        if (!List.of("ONGOING", "COMPLETED", "UPCOMING")
                .contains(project.getStatus().toUpperCase())) {
            throw new IllegalArgumentException("Invalid project status");
        }

        project.setStatus(project.getStatus().toUpperCase());

        if (project.getProgress() == null) {
            project.setProgress(0);
        }

        if (project.getProgress() < 0 || project.getProgress() > 100) {
            throw new IllegalArgumentException("Progress must be between 0 and 100");
        }

        if ("COMPLETED".equals(project.getStatus())) {
            project.setProgress(100);
        }
    }
}
