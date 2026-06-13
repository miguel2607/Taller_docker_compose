# Dockerfile para la API de Jugadores de Fútbol

# Partir de una imagen base oficial de Maven con Java
FROM maven:3.9-eclipse-temurin-17-alpine AS build

# Definir directorio de trabajo
WORKDIR /app

# Copiar el archivo pom.xml primero (para aprovechar cache de Docker)
COPY pom.xml .

# Descargar las dependencias (esta capa se cachea si pom.xml no cambia)
RUN mvn dependency:go-offline -B

# Copiar el código fuente
COPY src ./src

# Compilar la aplicación
RUN mvn clean package -DskipTests

# Etapa final: imagen más pequeña para producción
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiar el JAR compilado desde la etapa de build
COPY --from=build /app/target/*.jar app.jar

# Exponer el puerto que usa la aplicación
EXPOSE 8080

# Definir el comando que inicia la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
