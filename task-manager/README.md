# Task Manager API

Spring Boot 3 + PostgreSQL REST API for managing tasks.

## Endpoints
- GET /tasks — list all tasks
- GET /tasks/{id} — retrieve one task
- POST /tasks — create a task
- PUT /tasks/{id} — update a task
- DELETE /tasks/{id} — delete a task

## Setup
- Java 17+, Maven, PostgreSQL installed.
- Create DB: task_db, user: tasks_user, pass: tasks_pass.

## Run
```bash
mvn clean spring-boot:run

