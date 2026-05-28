# ── BUILD STAGE ──────────────────────────────────────────────
FROM eclipse-temurin:17-jdk-jammy AS build

WORKDIR /app

# Copia wrapper primero — si no cambia, Docker reutiliza el cache
COPY gradlew .
COPY gradle/ gradle/
RUN chmod +x gradlew

# Descarga dependencias en capa separada (solo se repite si cambia build.gradle)
COPY build.gradle settings.gradle ./
RUN ./gradlew dependencies --no-daemon --quiet

# Copia fuentes y compila
COPY src/ src/
RUN ./gradlew clean bootJar --no-daemon -x test

# ── RUNTIME STAGE ────────────────────────────────────────────
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Usuario no-root por seguridad
RUN groupadd --system appgroup && useradd --system --gid appgroup appuser

COPY --from=build /app/build/libs/*.jar app.jar
RUN chown appuser:appgroup app.jar

USER appuser

EXPOSE 8080

ENTRYPOINT ["java", \
  "-Xms256m", "-Xmx512m", \
  "-XX:+UseContainerSupport", \
  "-XX:MaxRAMPercentage=75.0", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-jar", "app.jar"]