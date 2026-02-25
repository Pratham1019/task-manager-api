package com.pratham.taskmanager.service;

import com.pratham.taskmanager.exception.InvalidTaskException;
import com.pratham.taskmanager.exception.TaskNotFoundException;
import com.pratham.taskmanager.model.Task;
import com.pratham.taskmanager.model.TaskStatus;
import com.pratham.taskmanager.repository.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;

public class TaskService {
    private final TaskRepository taskRepository;
    private long nextId = 1;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(String title, String description) {
        if (title == null || title.isBlank()) {
            throw new InvalidTaskException("Title cannot be empty");
        }

        if (description == null) {
            description = "";
        }

        long id = nextId++;
        LocalDateTime now = LocalDateTime.now();

        Task task = new Task(id, title, description, TaskStatus.PENDING, now, now);
        taskRepository.save(task);

        return task;
    }

    public Task getTask(long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found."));
    }

    public void deleteTask(long id) {
        if (!taskRepository.deleteById(id)) {
            throw new TaskNotFoundException("Task with id " + id + " not found.");
        }
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task markCompleted(long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found."));

        if (task.getStatus() == TaskStatus.PENDING) {
            task.setStatus(TaskStatus.COMPLETED);
            task.setUpdatedAt(LocalDateTime.now());
        }

        return task;
    }
}
