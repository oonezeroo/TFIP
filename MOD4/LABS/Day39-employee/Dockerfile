# Build Angular
FROM node:22 AS ngbuild

WORKDIR /day39-frontend

# Install angular 
RUN npm i -g @angular/cli@17.3.8

COPY day39-frontend/angular.json .
COPY day39-frontend/package*.json .
COPY day39-frontend/tsconfig*.json .
COPY day39-frontend/src src

# Install modules
RUN npm ci 
RUN ng build

# Build Spring Boot
FROM openjdk:21 AS javabuild

WORKDIR /day39

COPY day39/mvnw .
COPY day39/pom.xml .
COPY day39/.mvn .mvn
COPY day39/src src

# copy angular files to spring boot
COPY --from=ngbuild /day39-frontend/dist/day39-frontend/browser/ src/main/resources/static

# produce target/day39-0.0.1-SNAPSHOT.jar
RUN ./mvnw package -Dmaven.test.skip=true

# Run container
FROM openjdk:21 

WORKDIR /app

COPY --from=javabuild /day39/target/day39-0.0.1-SNAPSHOT.jar app.jar

ENV PORT=8080 SPRING_DATASOURCE_URL= SPRING_DATASOURCE_USERNAME= SPRING_DATASOURCE_PASSWORD= SPACES_KEY_SECRET= SPACES_KEY_ACCESS= SPRING_MVC_HIDDENMETHOD_FILTER_ENABLED= 
 

EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar app.jar