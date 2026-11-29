# Étape 1 : Build Maven
FROM maven:3.9-eclipse-temurin-21-alpine AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Compile et lance les tests unitaires (si un test échoue, le build s'arrête !)
RUN mvn clean package -Dtest=*ServiceTest
#Sauf le test SpringBoot; donc uniquements les tests services

# Étape 2 : Runtime léger
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
