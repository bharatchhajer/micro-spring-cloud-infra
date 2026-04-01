FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/order-service-0.0.1-SNAPSHOT.jar order-service.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "order-service.jar"]
