FROM maven:3.9-eclipse-temurin-25 AS builder

WORKDIR /build

COPY pom.xml .
RUN mvn -B dependency:go-offline -DskipTests

COPY src ./src
RUN mvn -B clean package -DskipTests

FROM eclipse-temurin:25-jre-jammy

WORKDIR /app

RUN useradd -r -u 1001 appuser && mkdir -p /app/logs && chown -R appuser:appuser /app

COPY --from=builder --chown=appuser:appuser /build/target/*.jar app.jar

USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]