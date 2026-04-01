FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/product-service-0.0.1-SNAPSHOT.jar product-service.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "product-service.jar"]
