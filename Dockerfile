# Use Java 21 runtime
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
# Copy the JAR created by Maven into the container
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]