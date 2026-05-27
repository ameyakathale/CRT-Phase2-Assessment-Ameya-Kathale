# Q19 - Dockerfile for Spring Boot app

FROM eclipse-temurin:21-jre

# Copy the built JAR into the container
COPY target/app.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

# Build:  docker build -t myapp:latest .
# Run:    docker run -p 8080:8080 myapp:latest
