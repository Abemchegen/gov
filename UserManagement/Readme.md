## Running the Project with Docker

This project provides Docker and Docker Compose configurations for easy setup and deployment of the Java Spring Boot microservice.

### Project-Specific Docker Requirements

- **Java Version:** Uses Eclipse Temurin JDK 21 for building and JRE 21 for running the application (see `Dockerfile`).
- **Build Tool:** Maven Wrapper (`mvnw`) is used for building the project inside the container.

### Build and Run Instructions

1. **Build and Start the Application:**

   - From the project root, run:
     ```sh
     docker compose up --build
     ```
   - This will build the application using the provided `Dockerfile` and start the service defined in `docker-compose.yml`.

2. **Accessing the Application:**
   - The Spring Boot application is exposed on port **8080**. Access it via `http://localhost:8080`.

### Environment Variables

- No required environment variables are specified in the Docker or Compose files by default.
- If you need to set environment variables, you can create a `.env` file and uncomment the `env_file` line in `docker-compose.yml`.

### Special Configuration

- The application runs as a non-root user (`appuser`) for improved security.
- JVM options are set for container-aware memory management: `-XX:MaxRAMPercentage=80.0 -XX:+UseContainerSupport`.
- If you need to add a database (e.g., PostgreSQL), follow the commented example in `docker-compose.yml` and update `depends_on` as needed.

### Ports

- **java-app:**
  - Exposes port **8080** (mapped to host port 8080).

---

_Refer to the commented sections in `docker-compose.yml` for guidance on adding database services or additional configuration._
