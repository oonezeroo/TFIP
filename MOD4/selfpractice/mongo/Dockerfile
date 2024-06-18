# Build Angular
FROM node:22 AS ngbuild

WORKDIR /mongocrud-fe

# Install angular 
RUN npm i -g @angular/cli@17.3.8

COPY mongocrud-fe/angular.json .
COPY mongocrud-fe/package*.json .
COPY mongocrud-fe/tsconfig*.json .
COPY mongocrud-fe/src src

# Install modules
RUN npm ci 
RUN ng build

# Build Spring Boot
FROM openjdk:21 AS javabuild

WORKDIR /mongo-crud

COPY mongo-crud/mvnw .
COPY mongo-crud/pom.xml .
COPY mongo-crud/.mvn .mvn
COPY mongo-crud/src src

# copy angular files to spring boot
COPY --from=ngbuild /mongocrud-fe/dist/mongocrud-fe/browser/ src/main/resources/static

# produce target/mongo-crud-0.0.1-SNAPSHOT.jar
RUN ./mvnw package -Dmaven.test.skip=true

# Run container
FROM openjdk:21 

WORKDIR /app

COPY --from=javabuild /mongo-crud/target/mongo-crud-0.0.1-SNAPSHOT.jar app.jar

ENV PORT=8080 SPACES_SECRETKEY= SPACES_ACCESSKEY= SPRING_DATA_MONGODB_URI=
 

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar app.jar