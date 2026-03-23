# Build stage
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY common/pom.xml common/
COPY oss/pom.xml oss/
COPY gateway/pom.xml gateway/
COPY demo/pom.xml demo/
RUN mvn dependency:go-offline -B
COPY . .
RUN mvn clean package -DskipTests -B

# Runtime stage
FROM eclipse-temurin:17-jre
WORKDIR /app

RUN apt-get update && apt-get install -y \
    && rm -rf /var/lib/apt/lists/*

COPY --from=builder /app/common/target/*.jar /app/common.jar
COPY --from=builder /app/oss/target/*.jar /app/oss.jar
COPY --from=builder /app/gateway/target/*.jar /app/gateway.jar
COPY --from=builder /app/demo/target/*.jar /app/demo.jar

EXPOSE 8080 8081 8082 8083

ENTRYPOINT ["java", "-jar", "/app/gateway.jar"]
