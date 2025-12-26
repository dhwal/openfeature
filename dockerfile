# Stage 1: Builder - Compile with Maven
FROM eclipse-temurin:21-jdk-jammy AS builder
WORKDIR /app

# Copy pom.xml and download dependencies (cache layer)
COPY pom.xml mvnw ./
COPY .mvn .mvn
RUN ./mvnw dependency:go-offline -B

# Copy source code and compile
COPY src ./src
RUN ./mvnw clean compile package -DskipTests -B

# Stage 2: Runtime - Copy JAR and run
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Create non-root user
RUN adduser --disabled-password --gecos '' springuser
USER springuser

# Copy compiled JAR from builder stage
COPY --from=builder /app/target/*.jar app.jar

# JVM optimizations for containers
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]
