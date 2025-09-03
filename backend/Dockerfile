# Multi-stage build for Spring Boot application
FROM maven:3.8-openjdk-17 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml first for better caching
COPY pom.xml .

# Download dependencies with retries and clean cache if needed
RUN mvn clean || true
RUN mvn dependency:go-offline -B || mvn dependency:go-offline -B || mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application with retries
RUN mvn clean package -DskipTests -o || \
    mvn clean package -DskipTests || \
    mvn clean package -DskipTests

# Runtime stage - using the same image to avoid compatibility issues
FROM maven:3.8-openjdk-17

WORKDIR /app

# Copy the built JAR from build stage
COPY --from=build /app/target/*.jar app.jar

# Expose port
EXPOSE 8085

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]