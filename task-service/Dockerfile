FROM eclipse-temurin:25-jre-alpine

WORKDIR /app

ARG JAR_FILE=target/task-service-*.jar
COPY ${JAR_FILE} app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","/app/app.jar"]
