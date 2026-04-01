FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/account-service-0.0.1-SNAPSHOT.jar account-service.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "account-service.jar"]
