#FROM amazoncorretto:17
FROM openjdk:17-jdk-slim

VOLUME /tmp
EXPOSE 8089
# Copy the jar file into our app
#COPY build/libs/*.jar /app/app.jar
#COPY build/libs/*.jar app.jar
COPY build/libs/hajj-Tracking-0.0.1-SNAPSHOT.jar app.jar


#CMD ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/app/app.jar"]

# Expose port 8080 for the application
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
#ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/app.jar"]





#./gradlew clean build
#docker build -t hash-spring .
