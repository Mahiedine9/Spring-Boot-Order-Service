# Build
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml ./pom.xml
COPY authService/pom.xml ./authService/pom.xml
COPY preparation/pom.xml ./preparation/pom.xml
COPY withdrawal/pom.xml  ./withdrawal/pom.xml
RUN mvn -q -DskipTests -pl withdrawal -am dependency:go-offline
COPY withdrawal/src ./withdrawal/src
RUN mvn -q -DskipTests -pl withdrawal -am package

# Runtime
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /build/withdrawal/target/*.jar app.jar
ENV SERVER_PORT=8082
EXPOSE 8082
ENTRYPOINT ["java","-jar","/app/app.jar"]
