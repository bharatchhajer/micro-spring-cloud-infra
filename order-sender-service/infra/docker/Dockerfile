FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/order-sender-service-0.0.1-SNAPSHOT.jar order-sender-service.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "order-sender-service.jar"]
