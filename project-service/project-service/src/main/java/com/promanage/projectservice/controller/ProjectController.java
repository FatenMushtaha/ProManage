package com.promanage.projectservice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.promanage.projectservice.entity.Project;
import com.promanage.projectservice.service.ProjectService;


@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        return service.createProject(project);
    }

    @GetMapping
    public List<Project> getProjects() {
        return service.getAllProjects();
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id, @RequestBody Project project) {
        Project existing = service.getProjectById(id);
        existing.setName(project.getName());
        existing.setDescription(project.getDescription());
        existing.setStatus(project.getStatus());
        return service.updateProject(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteProject(@PathVariable Long id) {
        service.deleteProject(id);
    }

}
