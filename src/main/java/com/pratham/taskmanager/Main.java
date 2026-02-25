package com.pratham.taskmanager;

import com.sun.net.httpserver.HttpServer;
import com.pratham.taskmanager.controller.TaskController;
import com.pratham.taskmanager.repository.TaskRepository;
import com.pratham.taskmanager.server.TaskHttpHandler;
import com.pratham.taskmanager.service.TaskService;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        TaskRepository taskRepository = new TaskRepository();
        TaskService taskService = new TaskService(taskRepository);
        TaskController taskController = new TaskController(taskService);

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/tasks", new TaskHttpHandler(taskController));
        server.setExecutor(null);

        server.start();
        System.out.println("Server started on http://localhost:8080");
    }
}
