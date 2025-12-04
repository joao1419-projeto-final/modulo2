# ==========================
# BUILD
# ==========================
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copia pom e baixa dependências
COPY pom.xml ./
RUN mvn -q dependency:go-offline

# Copia código e builda
COPY src ./src
RUN mvn -q clean package -DskipTests

# ==========================
# RUNTIME
# ==========================
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copia JAR do build
COPY --from=build /app/target/*.jar app.jar

# Variáveis de ambiente para Logback GELF
ENV GRAYLOG_HOST=graylog
ENV GRAYLOG_PORT=12201

# Porta da aplicação
EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
