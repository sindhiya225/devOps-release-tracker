# DevOps Release Tracker

DevOps Release Tracker is a Spring Boot backend project built to showcase release management, project ownership, and deployment status monitoring in a way that aligns closely with DevOps and release orchestration teams such as AutoRABIT.

## Why this project is resume-worthy

- Demonstrates layered Spring Boot architecture using controller, service, repository, DTO, model, config, and exception packages
- Implements JWT authentication and role-based access for `ADMIN` and `DEVELOPER`
- Models real release lifecycle states: `PENDING`, `IN_PROGRESS`, `DEPLOYED`, and `FAILED`
- Includes pagination, validation, logging, Swagger API docs, and clean exception handling
- Supports H2 for quick demo runs, with PostgreSQL and MySQL profiles ready for interview discussions

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA (Hibernate)
- H2 / PostgreSQL / MySQL
- Maven
- Swagger / OpenAPI

## Features

### Authentication

- Register user and receive JWT
- Login and receive JWT

### User Management

- Create users
- List all users

### Project Management

- Create a project
- Assign users to projects
- Get all projects
- Get project by id

### Release Management

- Create a release for a project
- Update release status
- View release history by project
- Filter releases by status
- Enforce that release creators are assigned to the project

## Package Structure

```text
com.project.devops
├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── security
└── service
```

## API Endpoints

### Auth APIs

- `POST /api/v1/auth/register`
- `POST /api/v1/auth/login`

### User APIs

- `POST /api/v1/users`
- `GET /api/v1/users`

### Project APIs

- `POST /api/v1/projects`
- `GET /api/v1/projects`
- `GET /api/v1/projects/{id}`

### Release APIs

- `POST /api/v1/releases`
- `PUT /api/v1/releases/{id}`
- `GET /api/v1/releases/project/{projectId}?page=0&size=10`
- `GET /api/v1/releases/status/{status}?page=0&size=10`

## Security Model

- `ADMIN` can create users and projects
- `ADMIN` and `DEVELOPER` can create and update releases
- Authenticated users can read users, projects, and releases
- JWT is required on secured routes using `Authorization: Bearer <token>`

## Seeded Demo Data

The application seeds sample records on first startup:

- Admin user: `admin@devops.com` / `Admin@123`
- Developer user: `developer@devops.com` / `Developer@123`
- Project: `Payment Service`
- Release: `v1.0.0`

## How to Run

### 1. Start the application

```bash
mvn spring-boot:run
```

### 2. Open Swagger

- `http://localhost:8080/swagger-ui.html`

### 3. Use a database profile if needed

PostgreSQL:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

MySQL:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Sample API Payloads

### Register

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "password": "Rahul@123",
  "role": "DEVELOPER"
}
```

### Login

```json
{
  "email": "admin@devops.com",
  "password": "Admin@123"
}
```

### Create Project

```json
{
  "name": "Notification Service",
  "description": "Owns release plans and production rollout visibility for notifications.",
  "assignedUserIds": [1, 2]
}
```

### Create Release

```json
{
  "version": "v1.1.0",
  "status": "PENDING",
  "releaseDate": "2026-05-01",
  "description": "Introduces release approval workflow and deployment summary improvements.",
  "projectId": 1,
  "createdByUserId": 2
}
```

### Update Release Status

```json
{
  "status": "DEPLOYED"
}
```

## Suggested Postman Demo Flow

1. Login as admin and copy the JWT token.
2. Create a new developer user.
3. Create a new project and assign users.
4. Create a release under that project.
5. Update release status from `PENDING` to `IN_PROGRESS` to `DEPLOYED`.
6. Query release history by project and by status.

## Interview Talking Points

- Why JWT was chosen over session-based auth
- How layered architecture improves maintainability and testability
- Why DTOs are used instead of exposing entities directly
- How role-based authorization secures write operations
- How the project could be extended with CI/CD hooks, audit trails, and release approval workflows

## Next Resume Upgrade Ideas

- Add Docker and Docker Compose
- Add Flyway migrations
- Add audit logging for release transitions
- Add unit tests for services and controller integration tests
- Add CI pipeline using GitHub Actions
