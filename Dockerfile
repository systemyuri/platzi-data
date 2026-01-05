# Etapa 1: Build con Maven 3.9.11 y JDK 21 (compilación)
FROM maven:3.9.11-eclipse-temurin-21 AS build
COPY --chown=maven:maven . /app
WORKDIR /app
USER maven
RUN mvn clean package -DskipTests

# Etapa 2: Runtime con JDK 21 (ejecución)
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar platzi_play.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "platzi_play.jar"]