FROM openjdk:21-jdk-bullseye AS builder 

LABEL MAINTAINER="xypeh"
LABEL APPLICATION="movie"

ARG APP_DIR=/app


WORKDIR /app


COPY mvnw .
COPY pom.xml .
COPY .mvn .mvn
COPY src src


RUN ./mvnw package -Dmaven.test.skip=true


FROM openjdk:21-jdk-bullseye

WORKDIR /app_run


COPY --from=builder /app/target/ibf-b4-ssf-assessment-0.0.1-SNAPSHOT.jar movie.jar


ENV PORT=8080
ENV SPRING_DATA_REDIS_HOST=localhost 
ENV SPRING_DATA_REDIS_PORT=6379
ENV SPRING_DATA_REDIS_USERNAME=NOT_SET
ENV SPRING_DATA_REDIS_PASSWORD=NOT_SET

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar movie.jar
