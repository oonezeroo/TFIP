FROM maven:3-eclipse-temurin-21

# create the appserver dir

ARG dir=/appserver
WORKDIR ${dir}

#copy everything we need to app server dir
COPY mvnw.cmd .
COPY mvnw .
COPY pom.xml .
COPY src src
COPY .mvn .mvn

# build app, skip test
RUN mvn package -Dmaven.test.skip=true


#spec & expose port
ENV PORT=8080


EXPOSE ${PORT}

#instead of . it's an underscore as per application.properties file
ENV SPRING_DATA_REDIS_HOST=localhost 
ENV SPRING_DATA_REDIS_PORT=6379
ENV SPRING_DATA_REDIS_USERNAME=NOT_SET
ENV SPRING_DATA_REDIS_PASSWORD=NOT_SET

# start app using cmd or entrypoint
ENTRYPOINT SERVER_PORT=${PORT} java -jar target/day16workshop-0.0.1-SNAPSHOT.jar