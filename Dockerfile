# --- Stage 1: Build JAR ---
#FROM amazoncorretto:17
FROM openjdk:17-jdk-slim
# Set the working directory
WORKDIR /app

VOLUME /tmp

# Copy the jar file into our app
#COPY build/libs/*.jar /app/app.jar
#COPY build/libs/*.jar app.jar

COPY gradlew .
COPY gradle/ gradle/
#COPY build.gradle .
#COPY settings.gradle .
COPY build.gradle settings.gradle ./
COPY src/ src/


# Ensure the JAR file exists
#RUN ls -l build/libs


# --- Stage 2: Minimal runtime image ---
FROM openjdk:17-jdk-slim

WORKDIR /app

COPY build/libs/hajj-tracking-0.0.1-SNAPSHOT.jar app.jar


CMD ["java", "-jar", "app.jar"]
#CMD ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/app/app.jar"]

# Expose port 8080 for the application
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]






#how to run :
#./gradlew clean build
#docker build -t hash-spring .
