# Build stage

FROM maven:3-eclipse-temurin-21 AS builder

#label docker file
LABEL MAINTAINER="xypeh"
LABEL APPLICATION="Day14Lecture"

ARG APP_DIR=/app

#dir where it will contain your src and target
WORKDIR ${APP_AIR}

# copy all required file  to build the app into the image app folder
COPY mvnw.cmd .
COPY mvnw .
COPY pom.xml .
COPY src src
COPY .mvn .mvn



# use run cmd to run mvn cmd to build the package, exclude unit testing
# download maven dependencies and building your jar file into target folder
RUN mvn package -Dmaven.test.skip=true

# run on which port other than 8080
ENV PORT=8081

EXPOSE ${PORT}


#instead of . it's an underscore as per application.properties file
ENV SPRING_DATA_REDIS_HOST=localhost 
ENV SPRING_DATA_REDIS_PORT=6379
ENV SPRING_DATA_REDIS_USERNAME=NOT_SET
ENV SPRING_DATA_REDIS_PASSWORD=NOT_SET

ENTRYPOINT SERVER_PORT=${PORT} java -jar target/day14lecture-0.0.1-SNAPSHOT.jar