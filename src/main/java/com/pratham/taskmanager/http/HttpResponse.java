package com.pratham.taskmanager.http;

import java.util.Map;

public record HttpResponse(
        int statusCode,
        String body,
        Map<String, String> headers
) {

    public HttpResponse {
        body = body == null ? "" : body;
        headers = headers == null ? Map.of(): headers;

        if (statusCode == 204 && !body.isEmpty()) {
            throw new IllegalArgumentException("204 responses must not contain a body");
        }
    }

    // Success
    public static HttpResponse ok(String body) {
        return new HttpResponse(
                200,
                body,
                Map.of("Content-Type", "application/json")
        );
    }

    public static HttpResponse created(String body) {
        return new HttpResponse(
                201,
                body,
                Map.of("Content-Type", "application/json")
        );
    }

    public static HttpResponse noContent() {
        return new HttpResponse(
                204,
                "",
                Map.of()
        );
    }

    // Errors
    public static HttpResponse badRequest(String msg) {
        String json = """
                {
                    "error": "Bad Request",
                    "message": "%s"
                }
                """.formatted(msg);

        return new HttpResponse(
                400,
                json,
                Map.of("Content-Type", "application/json")
        );
    }

    public static HttpResponse notFound(String msg) {
        String json = """
                {
                    "error": "Not Found",
                    "message": "%s"
                }
                """.formatted(msg);

        return new HttpResponse(
                404,
                json,
                Map.of("Content-Type", "application/json")
        );
    }

    // Server errors
    public static HttpResponse internalServerError(String msg) {
        String json = """
                {
                  "error": "Internal Server Error",
                  "message": "%s"
                }
                """.formatted(msg);

        return new HttpResponse(
                500,
                json,
                Map.of("Content-Type", "application/json")
        );
    }
}
