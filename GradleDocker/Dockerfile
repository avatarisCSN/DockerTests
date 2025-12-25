FROM eclipse-temurin:17-jdk

# не важно
WORKDIR /app

COPY build/libs/GradleDocker-1.0.0.jar app.jar

# не важно
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]