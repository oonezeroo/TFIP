FROM openjdk:21-jdk-bullseye AS builder

LABEL MAINTAINER="xypeh"
LABEL APPLICATION="Day17weather"

ARG APP_DIR=/app

# create a directory
WORKDIR /app

# COPY mvnw.cmd .
COPY mvnw .
COPY pom.xml .
COPY .mvn .mvn
COPY src src

# target/day17weatherworkshop-0.0.1-SNAPSHOT.jar
RUN ./mvnw package -Dmaven.test.skip=true

## Run
ENV API_KEY=abc123
ENV PORT=8080

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar target/day17weatherworkshop-0.0.1-SNAPSHOT.jar

