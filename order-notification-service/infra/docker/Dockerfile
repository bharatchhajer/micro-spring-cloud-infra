FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/order-notification-service-0.0.1-SNAPSHOT.jar order-notification-service.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "order-notification-service.jar"]
