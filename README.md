# Task Manager API

A RESTful task management API built with Spring Boot, featuring full CRUD operations, request validation, centralized error handling, and a lightweight web UI for quick testing.

## Features

- **Full CRUD** — create, read, update, and delete tasks
- **Validation** — enforces required fields and future-only deadlines using Jakarta Bean Validation
- **Centralized error handling** — consistent JSON error responses for not-found, validation, and unexpected errors
- **Persistent storage** — file-based H2 database, so data survives restarts
- **Layered architecture** — clean separation between Controller, Service, and Repository layers
- **Simple web client** — a static HTML page for interacting with the API without Postman
- **Unit tested** — service layer covered with JUnit 5 and Mockito

## Tech Stack

- **Java 21**
- **Spring Boot 4** (Web, Data JPA, Security, Validation)
- **H2 Database** (file-based)
- **Maven**
- **JUnit 5 + Mockito** for testing

## Getting Started

### Prerequisites

- Java 21+
- Maven (or use the included wrapper)

### Run the application

```bash
./mvnw spring-boot:run
```

The API will start at `http://localhost:8080`.

A basic web UI is available at `http://localhost:8080/index.html`.

### Run tests

```bash
./mvnw test
```

## API Endpoints

| Method | Endpoint       | Description              |
|--------|----------------|--------------------------|
| GET    | `/tasks`       | Get all tasks            |
| GET    | `/tasks/{id}`  | Get a task by ID         |
| POST   | `/tasks`       | Create a new task        |
| PUT    | `/tasks/{id}`  | Update an existing task  |
| DELETE | `/tasks/{id}`  | Delete a task            |

### Task Object

```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs, bread",
  "completed": false,
  "created": "2026-09-07T10:00:00",
  "deadline": "2026-09-10T18:00:00"
}
```

**Validation rules:**
- `title` — required, cannot be blank
- `description` — required, cannot be blank
- `deadline` — optional, but if provided must be in the future

### Example Requests

**Create a task**
```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy groceries","description":"Milk, eggs, bread","completed":false,"deadline":"2026-12-01T18:00:00"}'
```

**Get all tasks**
```bash
curl http://localhost:8080/tasks
```

**Update a task**
```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy groceries","description":"Milk, eggs, bread, butter","completed":true,"deadline":"2026-12-01T18:00:00"}'
```

**Delete a task**
```bash
curl -X DELETE http://localhost:8080/tasks/1
```

## Project Structure

```
src/main/java/com/Ashproject/taskManager/
├── Task.java                     # Task entity
├── TaskRepository.java           # JPA repository
├── TaskNotFoundException.java    # Custom exception
├── GlobalExceptionHandler.java   # Centralized error handling
├── SecurityConfig.java           # Security filter chain config
├── TaskManagerApplication.java   # Application entry point
├── controller/
│   └── TaskController.java       # REST endpoints
└── service/
    └── TaskService.java          # Business logic
```

## Database

Data is stored in a file-based H2 database at `./data/taskdb`. The H2 console is enabled for inspecting data directly:

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./data/taskdb`

## Roadmap

- [ ] Authentication and authorization (currently all endpoints are open)
- [ ] Pagination and filtering for `GET /tasks`
- [ ] Swagger / OpenAPI documentation

## License

This project is for educational/personal use.
