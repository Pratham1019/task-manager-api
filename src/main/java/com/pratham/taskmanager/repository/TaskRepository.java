package com.pratham.taskmanager.repository;

import com.pratham.taskmanager.model.Task;

import java.util.*;

/**
 * In-memory repository for storing Task objects.
 * Uses LinkedHashMap to preserve insertion order.
 * This implementation will later be replaced with a database-backed repository.
 */
public class TaskRepository {
    private final Map<Long, Task> storage = new LinkedHashMap<>();

    /**
     * Saves a new task.
     * Throws IllegalStateException if a task with the same ID already exists.
     */
    public Task save(Task task) {
        if (storage.containsKey(task.getId())) {
            throw new IllegalStateException("Task with same ID already exists.");
        }
        storage.put(task.getId(), task);
        return task;
    }

    /**
     * Returns the task with the given ID, or Optional.empty() if not found.
     */
    public Optional<Task> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    /**
     * Returns all tasks in insertion order.
     * A new list is returned to protect internal storage from modification.
     */
    public List<Task> findAll() {
        return new ArrayList<>(storage.values());
    }

    /**
     * Deletes a task by ID.
     * @return true if task existed and was removed, false otherwise.
     */
    public boolean deleteById(long id) {
        return storage.remove(id) != null;
    }
}
