
package com.rkfabricator.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.rkfabricator.entity.Project;
import com.rkfabricator.service.ProjectImageService;
import com.rkfabricator.service.ProjectService;

@RestController
@RequestMapping("/api/admin/projects")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "http://localhost:5174"
})
public class ProjectController {

    private final ProjectService projectService;
    private final ProjectImageService imageService;

    public ProjectController(
            ProjectService projectService,
            ProjectImageService imageService) {

        this.projectService = projectService;
        this.imageService = imageService;
    }

    // Get all projects
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // Get project by ID
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        return ResponseEntity.ok(projectService.getProjectById(id));
    }

    // Add project with multiple images
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> addProject(
            @RequestPart("project") Project project,
            @RequestPart(value = "images", required = false)
            MultipartFile[] images) {

        try {
            List<String> imagePaths = imageService.saveImages(images);
            project.setImagePaths(imagePaths);

            Project savedProject = projectService.addProject(project);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(savedProject);

        } catch (IOException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Update project with optional new images
    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> updateProject(
            @PathVariable Long id,
            @RequestPart("project") Project project,
            @RequestPart(value = "images", required = false)
            MultipartFile[] images) {

        try {
            if (images != null && images.length > 0) {
                List<String> imagePaths = imageService.saveImages(images);
                project.setImagePaths(imagePaths);
            }

            Project updatedProject =
                    projectService.updateProject(id, project);

            return ResponseEntity.ok(updatedProject);

        } catch (IOException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Delete project
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok("Project deleted successfully");
    }
    
}
