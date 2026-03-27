# Use Java 17 runtime
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy jar file
COPY target/library-api-1.0.0.jar app.jar

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]