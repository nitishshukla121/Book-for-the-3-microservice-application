# Use a lightweight OpenJDK base image
FROM openjdk:17-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the built JAR file into the container
COPY target/book-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your application listens on
EXPOSE <your-service-port>

# Define the command to run the application when the container starts
CMD ["java", "-jar", "app.jar"]