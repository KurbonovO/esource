FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY build/libs/*.jar app.jar

ENV arrays=5
ENV size=20
ENV min=5
ENV max=100

ENTRYPOINT ["java","-jar","app.jar"]