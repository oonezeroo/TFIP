#Build container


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


# after this line is another container!!!

# run container
FROM openjdk:21-jdk-bullseye

WORKDIR /app_run

# after this line is another server

COPY --from=builder /app/target/day17weatherworkshop-0.0.1-SNAPSHOT.jar weather.jar
# weather.jar just renaming only
# COPY --from=builder /app/target/day17weatherworkshop-0.0.1-SNAPSHOT.jar .
# this above is to preserve the name
# e.g. for react it will be using the node_module full path here

## Run
ENV API_KEY=abc123
ENV PORT=8080

EXPOSE ${PORT}

HEALTHCHECK --interval=30s --timeout=5s --start-period=5s --retries=3 CMD curl http://localhost:${PORT}/health || exit 1
# if doesnt return, it will wait 30s, no return will assume there is an error
# we call health, then gonna call httpbin
# tried 3 times will take is as failed
# the cmd will return 0 healthy or 1 unhealthy

ENTRYPOINT SERVER_PORT=${PORT} java -jar weather.jar

