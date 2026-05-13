# Étape 1: Construction multi-étapes - Build
FROM maven:3.8.4-openjdk-17-slim AS build

WORKDIR /app

# Copier les fichiers de configuration Maven
COPY backend/pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source
COPY backend/src ./src

# Compiler l'application Spring Boot
RUN mvn clean package -DskipTests

# Étape 2: Construction multi-étapes - Runtime
FROM openjdk:17-jdk-slim

WORKDIR /app

# Copier le JAR depuis l'étape de build
COPY --from=build /app/target/smart-clinic-backend-1.0.0.jar app.jar

# Configurer le point d'entrée
ENTRYPOINT ["java", "-jar", "app.jar"]

# Exposer le port
EXPOSE 8080

# Configuration supplémentaire
ENV JAVA_OPTS=""
ENV SPRING_PROFILES_ACTIVE=production