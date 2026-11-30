FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY catalog-service catalog-service
COPY inventory-service inventory-service
COPY cart-service cart-service
COPY order-service order-service
COPY payment-service payment-service
ARG MODULE
RUN mvn -B -pl "${MODULE}" -am package -DskipTests
FROM eclipse-temurin:21-jre
WORKDIR /app
ARG MODULE
COPY --from=build /build/${MODULE}/target/*.jar /app/app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
