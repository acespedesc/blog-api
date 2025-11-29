# Usamos la imagen oficial de OpenJDK 17 como base
FROM openjdk:17-jdk-slim

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiamos el JAR generado antes de levantar el contenedor en el directorio de trabajo
COPY target/blog-api-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto que usa Spring Boot (por defecto 8080)
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]