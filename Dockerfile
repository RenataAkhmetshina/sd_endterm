FROM eclipse-temurin:21-jre-alpine
LABEL maintainer="renata"
WORKDIR /app
COPY backend.jar my-backend-spring.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "my-backend-spring.jar"]