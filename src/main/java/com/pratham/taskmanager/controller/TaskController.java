package com.pratham.taskmanager.controller;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.pratham.taskmanager.dto.CreateTaskRequest;
import com.pratham.taskmanager.exception.InvalidTaskException;
import com.pratham.taskmanager.exception.TaskNotFoundException;
import com.pratham.taskmanager.http.HttpResponse;
import com.pratham.taskmanager.model.Task;
import com.pratham.taskmanager.service.TaskService;

import java.util.List;

public class TaskController {
    private final TaskService taskService;
    private static final Gson gson = new Gson();

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    public HttpResponse createTask(String body) {
        try {
            CreateTaskRequest request = gson.fromJson(body, CreateTaskRequest.class);
            String title = request.getTitle();
            String desc = request.getDescription();

            if (desc == null) {
                desc = "";
            }

            Task task = taskService.createTask(title, desc);
            return HttpResponse.created(gson.toJson(task));

        } catch (InvalidTaskException e) {
            return HttpResponse.badRequest(e.getMessage());

        } catch (JsonSyntaxException e) {
            return HttpResponse.badRequest("Malformed JSON");

        } catch (Exception e) {
            return HttpResponse.internalServerError("Unexpected error");
        }
    }

    public HttpResponse getTask(long id) {
        try {
            Task task = taskService.getTask(id);
            return HttpResponse.ok(gson.toJson(task));

        } catch (TaskNotFoundException e) {
            return HttpResponse.notFound(e.getMessage());

        } catch (Exception e) {
            return HttpResponse.internalServerError("Unexpected error");
        }
    }

    public HttpResponse getAllTasks() {
        try {
            List<Task> tasks = taskService.getAllTasks();
            return HttpResponse.ok(gson.toJson(tasks));

        } catch (Exception e) {
            return HttpResponse.internalServerError("Unexpected error");
        }
    }

    public HttpResponse deleteTask(long id) {
        try {
            taskService.deleteTask(id);
            return HttpResponse.noContent();

        } catch (TaskNotFoundException e) {
            return HttpResponse.notFound(e.getMessage());

        } catch (Exception e) {
            return HttpResponse.internalServerError("Unexpected error");
        }
    }

    public HttpResponse markCompleted(long id) {
        try {
            Task task = taskService.markCompleted(id);
            return HttpResponse.ok(gson.toJson(task));

        } catch (TaskNotFoundException e) {
            return HttpResponse.notFound(e.getMessage());
        } catch (Exception e) {
            return HttpResponse.internalServerError("Unexpected error");
        }
    }
}
