package com.promanage.taskservice.service;

import java.util.List;
import com.promanage.taskservice.entity.Task;

public interface TaskService {
    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Task task);

    void deleteTask(Long id);

}
