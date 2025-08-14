FROM openjdk:21-bullseye
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
COPY src/main/resources/static/app.js app.js
COPY src/main/resources/static/main.css main.css
ENTRYPOINT ["java","-jar","/app.jar"]
