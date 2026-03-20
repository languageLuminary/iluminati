# Stage 1: Build the application
# Use a Maven image with Java 21 to compile the code
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copy the pom.xml and source code into the container
COPY pom.xml .
COPY src ./src

# Package the application (skipping tests for speed)
RUN mvn clean package -DskipTests

# Stage 2: Run the application
# Use a lightweight Java runtime image
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy the compiled JAR file from the build stage
# The JAR name comes from the <artifactId> and <version> in pom.xml
COPY --from=build /app/target/Book-My-Doctor-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your app runs on (from application.yml)
EXPOSE 8085

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]