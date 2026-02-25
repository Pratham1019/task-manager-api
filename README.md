# Task Manager API

A lightweight RESTful Task Manager API built using pure Java (JDK HttpServer) without external web frameworks.

This project was created to deeply understand backend fundamentals such as:

- Manual HTTP routing
- Clean layered architecture
- Proper REST semantics
- DTO-based request handling
- Separation of concerns
- Dependency management using Maven

The goal is to master backend foundations before introducing frameworks like Spring Boot.

---

## Architecture

The project follows a clean layered design:

HttpHandler → Controller → Service → Repository

### HttpHandler
Handles low-level HTTP concerns:
- Routing
- Method detection
- Path parsing
- Writing HTTP responses

### Controller
Acts as a translation layer:
- Parses JSON requests
- Maps domain exceptions to HTTP responses
- Serializes responses using Gson

### Service
Contains business logic:
- Validation rules
- ID generation
- Idempotent operations
- Domain invariants

### Repository
In-memory data storage using `LinkedHashMap` to preserve insertion order.

---

## API Endpoints

### Create Task
**POST /tasks**

Request Body:
```json
{
  "title": "Learn HTTP",
  "description": "Understand server internals"
}
```

Returns:
- 201 Created
- 400 Bad Request

---

### Get All Tasks
**GET /tasks**

Returns:
- 200 OK
- Empty list if no tasks exist

---

### Get Task by ID
**GET /tasks/{id}**

Returns:
- 200 OK
- 404 Not Found

---

### Mark Task as Completed
**PATCH /tasks/{id}/complete**

Idempotent operation.

Returns:
- 200 OK
- 404 Not Found

---

### Delete Task
**DELETE /tasks/{id}**

Returns:
- 204 No Content
- 404 Not Found

---

## Design Decisions

- 201 Created is returned for successful resource creation.
- 204 No Content is used for successful deletion.
- Domain validation lives inside the Service layer.
- Controller strictly handles HTTP translation.
- Invalid HTTP states (e.g., 204 with body) are structurally prevented.
- JSON serialization is handled using Gson.
- The project uses Maven for reproducible builds.

---

## Running the Project

### Build
```bash
mvn clean package
```

### Run
Run the `Main` class from your IDE.

Server starts at:

http://localhost:8080

---

## Example Test (cURL)

Create a task:

```bash
curl -X POST http://localhost:8080/tasks \
     -H "Content-Type: application/json" \
     -d '{"title":"Learn HTTP","description":"Deep dive"}'
```

---

## Future Improvements

- Replace in-memory storage with PostgreSQL
- Add unit and integration tests
- Introduce concurrency executor
- Add request validation layer
- Migrate to Spring Boot while preserving architecture

---

## Purpose of This Project

This project intentionally avoids frameworks to build a strong understanding of:

- HTTP fundamentals
- Routing mechanics
- Clean architecture
- Backend design thinking

It serves as a foundation for future migration to Spring Boot and production-grade systems.