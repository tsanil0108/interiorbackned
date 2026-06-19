// com.interiordesign.service.ProjectService.java
package com.interiordesign.service;

import com.interiordesign.dto.ProjectRequestDTO;
import com.interiordesign.dto.ProjectResponseDTO;
import com.interiordesign.entity.Project;
import com.interiordesign.exception.ResourceNotFoundException;
import com.interiordesign.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    @Transactional
    public ProjectResponseDTO addProject(ProjectRequestDTO dto) {
        Project project = Project.builder()
                .title(dto.getTitle())
                .category(dto.getCategory())
                .imageUrl(dto.getImageUrl())
                .description(dto.getDescription())
                .images(dto.getImages())  // ✅ Make sure this is included
                .build();

        Project saved = projectRepository.save(project);
        return mapToResponseDTO(saved);
    }

    @Transactional
    public ProjectResponseDTO updateProject(Long id, ProjectRequestDTO dto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));

        project.setTitle(dto.getTitle());
        project.setCategory(dto.getCategory());
        project.setImageUrl(dto.getImageUrl());
        project.setDescription(dto.getDescription());
        project.setImages(dto.getImages());  // ✅ Make sure this is included

        Project updated = projectRepository.save(project);
        return mapToResponseDTO(updated);
    }

    @Transactional
    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project not found with id: " + id);
        }
        projectRepository.deleteById(id);
    }

    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<ProjectResponseDTO> getProjectsByCategory(String category) {
        return projectRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public ProjectResponseDTO getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
        return mapToResponseDTO(project);
    }

    public long countTotalProjects() {
        return projectRepository.count();
    }

    private ProjectResponseDTO mapToResponseDTO(Project project) {
        return ProjectResponseDTO.builder()
                .id(project.getId())
                .title(project.getTitle())
                .category(project.getCategory())
                .imageUrl(project.getImageUrl())
                .description(project.getDescription())
                .images(project.getImages())  // ✅ Make sure this is included
                .createdAt(project.getCreatedAt())
                .build();
    }
}