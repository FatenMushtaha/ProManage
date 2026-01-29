package com.promanage.taskservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.promanage.taskservice.entity.Task;
import com.promanage.taskservice.repository.TaskRepository;
import com.promanage.taskservice.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task createTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        return repository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found with id: " + id));
    }

    @Override
    public Task updateTask(Task task) {
        return repository.save(task); // حفظ التعديلات
    }

    @Override
    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

}
