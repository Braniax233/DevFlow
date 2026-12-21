# DevFlow

An engineering workflow platform for organising software projects, tracking delivery, and making development work visible.

## Initial milestone
- Project and task management REST API
- PostgreSQL persistence
- Request validation and consistent API errors
- Docker-based local development
- Automated build and test workflow

## Stack
Java 24, Spring Boot 3.5, Spring Data JPA, Flyway, PostgreSQL, Maven, Docker.

## Local development

Start the database and API with Docker Compose:

```bash
docker compose up --build
```

The API is available at `http://localhost:8080`. The Actuator health endpoint is available at `/actuator/health`.

For local development without Docker, start PostgreSQL and run:

```bash
mvn spring-boot:run
```

Configure the connection with `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`. Defaults are provided for the local Compose database.

## Database schema changes

Flyway owns the database schema. Add each schema change as a new, sequential migration under `src/main/resources/db/migration`, using the naming format `V<version>__<description>.sql`. Never edit a migration after it has been applied to a shared database; create a new migration instead.

Hibernate is configured with `ddl-auto: validate`, so it checks that entity mappings match the migrated schema without changing production data.

The initial migration creates the project and task tables and their relationship. For existing development databases created before Flyway was introduced, Flyway's baseline version is set to 1 so the initial migration is not replayed over existing tables. New empty databases apply migration V1 normally.

## Roadmap
1. Project and task management API.
2. Authentication, roles, and audit history.
3. Engineering metrics and activity feed.
4. GitHub integration and intelligent task suggestions.
5. Web client and production deployment.

Automation must deliver independently useful engineering work. It must never manufacture commits to inflate contribution counts.
