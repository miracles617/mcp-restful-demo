# 魔塔部署 - Spring Boot服务
FROM eclipse-temurin:17-jdk-alpine as builder

WORKDIR /app
COPY restful-service/pom.xml .
COPY restful-service/src ./src

RUN apk add --no-cache maven && \
    mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

ENV SERVER_PORT=8080
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
