package com.pratham.taskmanager.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.pratham.taskmanager.controller.TaskController;
import com.pratham.taskmanager.http.HttpResponse;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class TaskHttpHandler implements HttpHandler {
    private final TaskController taskController;

    public TaskHttpHandler(TaskController taskController) {
        this.taskController = taskController;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        HttpResponse response;

        try {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            String[] parts = path.split("/");

            if (method.equals("GET") && parts.length == 2 && parts[1].equals("tasks")) {
                response = taskController.getAllTasks();

            } else if (method.equals("GET") && parts.length == 3 && parts[1].equals("tasks")) {
                long id = Long.parseLong(parts[2]);
                response = taskController.getTask(id);

            } else if (method.equals("POST") && parts.length == 2 && parts[1].equals("tasks")) {
                String body = readBody(exchange);
                response = taskController.createTask(body);

            } else if (method.equals("DELETE") && parts.length == 3 && parts[1].equals("tasks")) {
                long id = Long.parseLong(parts[2]);
                response = taskController.deleteTask(id);

            } else if (method.equals("PATCH") && parts.length == 4 && parts[1].equals("tasks") && parts[3].equals("complete")) {

                long id = Long.parseLong(parts[2]);
                response = taskController.markCompleted(id);

            } else {
                response = HttpResponse.notFound("Endpoint not found");
            }
        } catch (NumberFormatException e) {
            response = HttpResponse.badRequest("Invalid ID format");
        } catch (Exception e) {
            e.printStackTrace();
            response = HttpResponse.internalServerError("Unexpected error");
        }

        writeResponse(exchange, response);
    }

    private String readBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        return new String(is.readAllBytes(), StandardCharsets.UTF_8);
    }

    private void writeResponse(HttpExchange exchange, HttpResponse response) throws IOException {
        byte[] bytes = response.body().getBytes(StandardCharsets.UTF_8);

        response.headers().forEach(
                (key, value) -> exchange.getResponseHeaders().add(key, value)
        );

        try {
            exchange.sendResponseHeaders(response.statusCode(), bytes.length);
            exchange.getResponseBody().write(bytes);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            exchange.close();
        }
    }
}
