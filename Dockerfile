# Etapa 1: Construcción (Build)
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /app

# Instalar dependencias necesarias para Gradle en Alpine
RUN apk add --no-cache bash fontconfig

# Pre-descargar dependencias de Gradle (optimización de caché de Docker)
COPY gradlew .
COPY gradle gradle
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY gradle.properties .
RUN ./gradlew dependencies --no-daemon

# Copiar el código fuente y compilar la aplicación Quarkus (fast-jar)
COPY src src
RUN ./gradlew build -Dquarkus.package.type=fast-jar -x test --no-daemon

# Etapa 2: Imagen final para producción (Run)
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copiar la estructura optimizada 'fast-jar' que genera Quarkus
COPY --from=builder /app/build/quarkus-app/lib/ ./lib/
COPY --from=builder /app/build/quarkus-app/*.jar ./
COPY --from=builder /app/build/quarkus-app/app/ ./app/
COPY --from=builder /app/build/quarkus-app/quarkus/ ./quarkus/

# Configurar puertos (8080 local y 9090 gRPC)
EXPOSE 8080 9090

# Variables de entorno por defecto (se pueden sobreescribir al correr el contenedor)
ENV JAVA_OPTS="-Dquarkus.http.host=0.0.0.0 -Djava.util.logging.manager=org.jboss.logmanager.LogManager"

# Comando de ejecución principal
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar quarkus-run.jar"]
