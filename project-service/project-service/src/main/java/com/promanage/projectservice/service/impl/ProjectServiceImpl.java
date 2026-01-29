package com.promanage.projectservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.promanage.projectservice.entity.Project;
import com.promanage.projectservice.repository.ProjectRepository;
import com.promanage.projectservice.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;

    public ProjectServiceImpl(ProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public Project createProject(Project project) {
        if (project == null) {
            throw new IllegalArgumentException("Project cannot be null");
        }
        return repository.save(project);
    }

    @Override
    public List<Project> getAllProjects() {
        return repository.findAll();
    }

    @Override
    public Project getProjectById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Project ID cannot be null");
        }
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project not found with id: " + id));
    }

    @Override
    public Project updateProject(Project project) {
        if (project == null || project.getId() == null) {
            throw new IllegalArgumentException("Project or Project ID cannot be null");
        }
        // Optional: تحقق من وجود المشروع قبل التحديث
        Project existing = getProjectById(project.getId());
        existing.setName(project.getName());
        existing.setDescription(project.getDescription());
        existing.setStatus(project.getStatus());
        return repository.save(existing);
    }

    @Override
    public void deleteProject(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Project ID cannot be null");
        }
        // Optional: تحقق من وجود المشروع قبل الحذف
        getProjectById(id);
        repository.deleteById(id);
    }
}
