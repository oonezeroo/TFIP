

#Build container

FROM openjdk:21-jdk-bullseye AS builder 

LABEL MAINTAINER="xypeh"
LABEL APPLICATION="upload"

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

COPY --from=builder /app/target/projectbe-0.0.1-SNAPSHOT.jar upload.jar
# weather.jar just renaming only
# COPY --from=builder /app/target/day17weatherworkshop-0.0.1-SNAPSHOT.jar .
# this above is to preserve the name
# e.g. for react it will be using the node_module full path here

## Run

ENV PORT=8080
ENV SPRING_DATASOURCE_URL= SPRING_DATASOURCE_USERNAME= SPRING_DATASOURCE_PASSWORD= SPACES_KEY_SECRET= SPACES_KEY_ACCESS=

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar upload.jar