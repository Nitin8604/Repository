# Buggy Project for SonarQube Analysis

This is a sample Java Maven project intentionally containing various bugs and code quality issues for demonstration purposes with SonarQube.

## Bugs Included

The `BuggyCalculator` class contains the following intentional issues:

1. **Unused private field** - `unusedField` is declared but never used.
2. **Hardcoded password** - `PASSWORD` contains a hardcoded password string.
3. **Division by zero** - `divide` method doesn't check for zero divisor.
4. **Null pointer exception** - `nullPointerBug` method dereferences a null string.
5. **Unused method** - `unusedMethod` is defined but only called without purpose.
6. **Poor exception handling** - `riskyOperation` uses generic Exception catch.
7. **Magic number** - `calculateMagic` uses the magic number 42.
8. **Array index out of bounds** - `riskyOperation` accesses array beyond bounds.

## Prerequisites

- Docker
- Docker Compose
- Maven (optional, for local build)

## Running SonarQube

1. Start SonarQube using Docker Compose:
   ```bash
   docker-compose up -d
   ```

2. Wait for SonarQube to start (check http://localhost:9000, default credentials: admin/admin)

3. Build the project:
   ```bash
   mvn clean compile
   ```

4. Run SonarQube analysis:
   ```bash
   mvn sonar:sonar
   ```
   Or using Docker scanner:
   ```bash
   docker run --rm -v $(pwd):/usr/src sonarsource/sonar-scanner-cli sonar-scanner
   ```

5. View results at http://localhost:9000

## Building with Docker

To build the Docker image:
```bash
docker build -t buggy-project .
```

To run the application (it will crash due to bugs):
```bash
docker run buggy-project
```
