FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/admin_service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 3001

ENTRYPOINT ["java", "-jar", "app.jar"]