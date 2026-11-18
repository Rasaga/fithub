# FitHub

**FitHub** is a fitness and activity tracking application designed to help users monitor their physical activity, manage workouts and track their fitness progress.

The project is built using **Java, Spring Boot and PostgreSQL**, following a microservices architecture and using Docker for containerization and deployment.

## Features

Planned features include:

- **Activity tracking:** register and manage physical activities such as walking, running and cycling.
- **Workout management:** create, organize and track workout sessions.
- **Progress monitoring:** visualize activity history and fitness progress over time.
- **User management:** manage user profiles and personal information.
- **Statistics:** access activity summaries and performance metrics.

## Tech stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Spring Boot | Application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Data persistence |
| PostgreSQL | Relational database |
| Flyway | Database schema migrations |
| Spring Boot Actuator | Application monitoring |
| Maven | Build and dependency management |
| Docker | Containerization |
| Docker Compose | Local development environment |

## Architecture

FitHub follows a **microservices architecture**, with independently developed services responsible for different application domains.

Current services:

| Service | Description |
|---|---|
| `activity-service` | Manages physical activities and their associated data. |

Additional services may be introduced as the application evolves.

## Project structure

```text
fithub/
├── services/
│   └── activity-service/
│       ├── src/
│       ├── Dockerfile
│       ├── pom.xml
│       └── mvnw
├── .env.example
├── compose.yaml
└── README.md
```

## Getting started

### Prerequisites

- Docker Engine
- Docker Compose V2

Java 21 is required for local development outside Docker.

### Clone the repository

```bash
git clone https://github.com/Rasaga/fithub.git
cd fithub
```

### Configure environment variables

Create a local environment file:

```bash
cp .env.example .env
```

Edit `.env` and configure your database password:

```dotenv
ACTIVITY_DB_PASSWORD=your_local_password
```

### Start the application

Build the Docker images and start the services:

```bash
docker compose up -d --build
```

### Verify application health

The activity service exposes a health endpoint at:

```text
http://localhost:8081/actuator/health
```

### Stop the application

```bash
docker compose down
```

Database data is persisted using Docker volumes.

To remove the containers and database volume, including all stored data:

```bash
docker compose down -v
```

## Local development

The Maven Wrapper is included in the `activity-service` module.

Run the application:

```bash
cd services/activity-service
./mvnw spring-boot:run
```

Run tests and verify the project:

```bash
./mvnw clean verify
```

## License

This project is licensed under the [MIT License](LICENSE).
