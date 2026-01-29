# Stage 1: Build with Maven and install CA certs
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Install CA certificates
RUN apt-get update && apt-get install -y ca-certificates

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Runtime image
FROM openjdk:17-jdk-slim

WORKDIR /app

COPY --from=build /app/target/CodeConnectWithContaner-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
