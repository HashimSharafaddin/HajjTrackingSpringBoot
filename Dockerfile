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
COPY build.gradle .
COPY settings.gradle .

# Build the JAR using Gradle
RUN ./gradlew clean build --no-daemon

# Ensure the JAR file exists
RUN ls -l build/libs

COPY ./build/libs/hajj-tracking-0.0.1-SNAPSHOT.jar app.jar


CMD ["java", "-jar", "app.jar"]
#CMD ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/app/app.jar"]

# Expose port 8080 for the application
EXPOSE 8080
#EXPOSE 8089

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
#ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/app.jar"]





#./gradlew clean build
#docker build -t hash-spring .
