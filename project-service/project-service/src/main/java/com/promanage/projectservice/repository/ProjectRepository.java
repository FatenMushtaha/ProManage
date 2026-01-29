package com.promanage.projectservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.promanage.projectservice.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
