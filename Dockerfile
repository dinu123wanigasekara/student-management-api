# Stage 1: Build the Spring Boot application
FROM maven:3.9.9-eclipse-temurin-17-alpine AS build

WORKDIR /app

COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src

RUN mvn -B clean package -DskipTests

# Stage 2: Minimal Java runtime
FROM eclipse-temurin:17-jre-alpine

# Pick up OS security fixes released after the base image was published
RUN apk upgrade --no-cache && adduser -S -D -H -u 10001 appuser

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Run as an unprivileged non-root user
USER 10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
