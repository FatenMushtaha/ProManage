package com.promanage.taskservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.promanage.taskservice.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
