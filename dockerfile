FROM maven:3.9.9-eclipse-temurin-17

# Install Python (for simple HTTP server)
RUN apt-get update && apt-get install -y python3 && apt-get clean

WORKDIR /usr/src/app

# Copy pom.xml & download dependencies first (cache layer)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code
COPY . .

# Run tests and start server
CMD mvn clean test && \
    echo "Serving Cucumber report on http://localhost:8086 ..." && \
    python3 -m http.server 8086 --directory target
