FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Step 1: Copy only pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Step 2: Copy source and build
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/Book-My-Doctor-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"]