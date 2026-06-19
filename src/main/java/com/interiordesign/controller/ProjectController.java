package com.interiordesign.controller;


import com.interiordesign.dto.ApiResponseDTO;
import com.interiordesign.dto.ProjectRequestDTO;
import com.interiordesign.dto.ProjectResponseDTO;
import com.interiordesign.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // Public: view all projects (Projects page / Featured Projects)
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<ProjectResponseDTO>>> getAllProjects(
            @RequestParam(required = false) String category) {

        List<ProjectResponseDTO> projects = (category == null || category.isBlank())
                ? projectService.getAllProjects()
                : projectService.getProjectsByCategory(category);

        return ResponseEntity.ok(ApiResponseDTO.success("Projects fetched successfully", projects));
    }

    // Public: view single project
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<ProjectResponseDTO>> getProjectById(@PathVariable Long id) {
        ProjectResponseDTO project = projectService.getProjectById(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Project fetched successfully", project));
    }

    // Admin only: add a new project
    @PostMapping
    public ResponseEntity<ApiResponseDTO<ProjectResponseDTO>> addProject(
            @Valid @RequestBody ProjectRequestDTO dto) {
        ProjectResponseDTO saved = projectService.addProject(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success("Project added successfully", saved));
    }

    // Admin only: update an existing project
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<ProjectResponseDTO>> updateProject(
            @PathVariable Long id, @Valid @RequestBody ProjectRequestDTO dto) {
        ProjectResponseDTO updated = projectService.updateProject(id, dto);
        return ResponseEntity.ok(ApiResponseDTO.success("Project updated successfully", updated));
    }

    // Admin only: delete a project
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Object>> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Project deleted successfully", null));
    }
}