# Use the official OpenJDK image
FROM openjdk:17

# Create and set the working directory
WORKDIR /app

# Copy all Java source files to container
COPY . /app

# Compile all Java files
RUN javac *.java

# Set the entry point to run Main class
CMD ["java", "MediatorApplication"]
