# Get Java Runtime
FROM eclipse-temurin:25-jre

# Create working directory
WORKDIR /app

# Copy existing JAR into Docker Image
COPY target/*.jar app.jar

# Application port
EXPOSE 8080

# Run Spring Boot Application
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar app.jar"]


#Dockerfile instruction	       Meaning
#FROM	         Java runtime environment use pannu
#WORKDIR	         Working folder create pannu
#COPY	         JAR file-ah copy pannu
#EXPOSE	         Application port 8080 nu declare pannu
#ENTRYPOINT	     Application start pannu