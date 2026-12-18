
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/shop_service-1.0.0.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]

