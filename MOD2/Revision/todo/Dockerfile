


#Build container

FROM openjdk:21-jdk-bullseye AS builder 

LABEL MAINTAINER="xypeh"
LABEL APPLICATION="todo"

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


# after this line is another container!!!

# run container
FROM openjdk:21-jdk-bullseye

WORKDIR /app_run

# after this line is another server

COPY --from=builder /app/target/todo-0.0.1-SNAPSHOT.jar todo.jar
# weather.jar just renaming only
# COPY --from=builder /app/target/day17weatherworkshop-0.0.1-SNAPSHOT.jar .
# this above is to preserve the name
# e.g. for react it will be using the node_module full path here

## Run

ENV PORT=8080
ENV SPRING_DATA_REDIS_HOST=localhost 
ENV SPRING_DATA_REDIS_PORT=6379
ENV SPRING_DATA_REDIS_USERNAME=NOT_SET
ENV SPRING_DATA_REDIS_PASSWORD=NOT_SET

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar todo.jar


