package com.portfolio.backend.service;

import com.portfolio.backend.model.Project;
import com.portfolio.backend.repository.ProjectRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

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

    // Create/save new project
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // Update an existing project
    public Project updateProject(Long id, Project updatedProject) {
        return projectRepository.findById(id).map(existing -> {
            existing.setTitle(updatedProject.getTitle());
            existing.setDescription(updatedProject.getDescription());
            existing.setGithubLink(updatedProject.getGithubLink());
            existing.setLiveDemoLink(updatedProject.getLiveDemoLink());
            return projectRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    // Delete a project
    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new RuntimeException("Project not found with id: " + id);
        }
        projectRepository.deleteById(id);
    }

    // Search project by title (case-insensitive)
    public List<Project> searchProjects(String keyword) {
        return projectRepository.findByTitleContainingIgnoreCase(keyword);
    }

    // Pagination + sorting support
    public Page<Project> getProjectsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("title").ascending());
        return projectRepository.findAll(pageable);
    }
}
