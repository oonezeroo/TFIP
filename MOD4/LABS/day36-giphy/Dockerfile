#=== Build Angular ===

From node:22 AS ngbuild

WORKDIR /frontend


#install angular
RUN npm i -g @angular/cli@17.3.8

COPY frontend/angular.json .
COPY frontend/package*.json .
COPY frontend/tsconfig*.json .
COPY frontend/src src


#install modiles , npm ci is faster than npm i, if npm ci successful then run ng build, if not ci failed, it will still run ng build
RUN npm ci
RUN ng build


# === build springboot ===
FROM openjdk:21 AS javabuild

WORKDIR /giphy

COPY giphy/mvnw .
COPY giphy/pom.xml .
COPY giphy/.mvn .mvn
COPY giphy/src src

# try running the above

# copy angular
COPY --from=ngbuild /frontend/dist/frontend/browser/ src/main/resources/static

# this will produce a file target/giphy-0.0.1-SNAPSHOT.jar
RUN ./mvnw package -Dmaven.test.skip=true

#run container
FROM openjdk:21

WORKDIR /app

COPY --from=javabuild /giphy/target/giphy-0.0.1-SNAPSHOT.jar app.jar

ENV PORT=8080 GIPHY_KEY=abc123



EXPOSE ${PORT}

ENTRYPOINT SERVER_PORT=${PORT} java -jar app.jar
