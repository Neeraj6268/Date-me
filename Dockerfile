FROM amazoncorretto:17.0.8-alpine
COPY build/libs/myapp-0.0.1-SNAPSHOT.jar ./myapp.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "myapp.jar"]