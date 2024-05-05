FROM openjdk:21-jdk-bullseye AS builder 

LABEL MAINTAINER="xypeh"
LABEL APPLICATION="brewery"

ARG APP_DIR=/app


WORKDIR /app


COPY mvnw .
COPY pom.xml .
COPY .mvn .mvn
COPY src src


RUN ./mvnw package -Dmaven.test.skip=true


FROM openjdk:21-jdk-bullseye

WORKDIR /app_run


COPY --from=builder /app/target/batch4-0.0.1-SNAPSHOT.jar brewery.jar


ENV PORT=8080

ENV spring_datasource_url = ${MYSQL_URL}
ENV spring_datasource_username = ${MYSQLUSER}
ENV spring_datasource_password = ${MYSQLPASSWORD}

ENV spring_data_mongodb_database=test
ENV spring_data_mongodb_port=${MONGOPORT}
ENV spring_data_mongodb_username=${MONGOUSER}
ENV spring_data_mongodb_password=${MONGOPASSWORD}
ENV spring_data_mongodb_host=${MONGOHOST}
ENV spring_data_mongodb_authentication-database=admin

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar brewery.jar
