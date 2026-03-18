FROM openjdk:21-jdk-slim

WORKDIR /recetas-api

# Copia el JAR generado por Spring Boot
COPY target/recetas-0.0.1-SNAPSHOT.jar app.jar

# Puerto típico de Spring Boot
EXPOSE 8080

# Ejecuta la aplicación
ENTRYPOINT ["java","-jar","app.jar"]