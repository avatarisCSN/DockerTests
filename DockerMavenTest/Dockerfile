# Берем готовый образ Java 17
FROM eclipse-temurin:17-jdk-alpine

# Копируем jar в контейнер
COPY target/demo-1.0.0.jar app.jar

# Указываем команду запуска
ENTRYPOINT ["java","-jar","/app.jar"]