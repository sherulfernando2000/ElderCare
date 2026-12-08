# ============================================================
# Multi-stage Dockerfile
# Stage 1: build with Maven
# Stage 2: lean runtime (no JDK, non-root user)
# ============================================================

# ── Stage 1: Build ───────────────────────────────────────────
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app

# Copy Maven wrapper + pom first (layer caching)
COPY pom.xml .
COPY .mvn/ .mvn/
COPY mvnw .

RUN chmod +x mvnw && ./mvnw dependency:go-offline -q

# Copy source and build (skip tests in Docker build; CI runs them separately)
COPY src/ src/
RUN ./mvnw package -DskipTests -q

# ── Stage 2: Runtime ─────────────────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Non-root user for security
RUN addgroup -S eldercare && adduser -S eldercare -G eldercare
USER eldercare

# Copy only the fat jar from the build stage
COPY --from=builder /app/target/*.jar app.jar

# Actuator ports + app port
EXPOSE 8080

# Health probe used by Docker / K8s
HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
  CMD wget -qO- http://localhost:8080/actuator/health/liveness || exit 1

ENTRYPOINT ["java", \
  "-XX:+UseContainerSupport", \
  "-XX:MaxRAMPercentage=75.0", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-jar", "app.jar"]
