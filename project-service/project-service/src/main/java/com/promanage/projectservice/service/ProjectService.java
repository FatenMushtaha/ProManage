package com.promanage.projectservice.service;

import java.util.List;
import com.promanage.projectservice.entity.Project;

public interface ProjectService {
    Project createProject(Project project);

    List<Project> getAllProjects();

    Project getProjectById(Long id);

    Project updateProject(Project project);

    void deleteProject(Long id);

}
