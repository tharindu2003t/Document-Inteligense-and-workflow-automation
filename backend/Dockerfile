# 1. Compile with Maven and Java 17.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn -B package -DskipTests

# 2. Install the native OCR library and English data for Tess4J.
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
RUN apt-get update && apt-get install -y --no-install-recommends tesseract-ocr tesseract-ocr-eng libfontconfig1 \
    && ln -s "$(dirname "$(find /usr/share/tesseract-ocr -name eng.traineddata -print -quit)")" /app/tessdata \
    && rm -rf /var/lib/apt/lists/*
ENV TESSDATA_PREFIX=/app/tessdata
# 3. Copy only the executable JAR and start the API.
COPY --from=build /build/target/documind-nova-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
