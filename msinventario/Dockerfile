FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml ./parent-pom.xml
COPY msinventario/pom.xml .
COPY msinventario/src ./src
RUN mkdir -p /root/.m2/repository/com/SistemaDeReserva/SistemaDeReservas-parent/1.0.0 && \
    cp parent-pom.xml /root/.m2/repository/com/SistemaDeReserva/SistemaDeReservas-parent/1.0.0/SistemaDeReservas-parent-1.0.0.pom
RUN mvn dependency:go-offline -B
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8090
ENTRYPOINT ["java", "-jar", "app.jar"]
